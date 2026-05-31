package com.wwp.drivingschool.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wwp.drivingschool.common.Result;
import com.wwp.drivingschool.pojo.Registrations;
import com.wwp.drivingschool.pojo.SubmissionMaterials;
import com.wwp.drivingschool.pojo.dto.RegistrationMaterialQueryDTO;
import com.wwp.drivingschool.pojo.dto.RegistrationWithMaterialsDTO;
import com.wwp.drivingschool.service.RegistrationsService;
import com.wwp.drivingschool.mapper.RegistrationsMapper;
import com.wwp.drivingschool.service.SubmissionMaterialsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;
import java.util.UUID;

/**
* @author Administrator
* @description 针对表【registrations(学员报名信息表)】的数据库操作Service实现
* @createDate 2025-04-16 17:50:42
*/
@Service
@RequiredArgsConstructor
public class RegistrationsServiceImpl extends ServiceImpl<RegistrationsMapper, Registrations>
    implements RegistrationsService{

    private final RegistrationsMapper registrationsMapper;
    private final SubmissionMaterialsService submissionMaterialService;

    @Override
    public boolean submitRegistration(String registrationId) {
        return registrationsMapper.submitRegistration(registrationId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Result saveRegistrationAndMaterials(RegistrationWithMaterialsDTO dto) {
        Registrations registration = dto.getRegistration();
        // 默认 status 为 0（保存）
        if (registration.getStatus() == null) {
            registration.setStatus(0);
        }
        SubmissionMaterials materials = dto.getMaterials();
        String registrationIds = registrationsMapper.seleteRegistrationId(registration.getUserId());
        boolean isSubmit = registration.getStatus() == 1;
        if (isSubmit) {
            registration.setReasonForReturn("");
        }
        // 判断是否为更新操作（通过 user_id 判断）
        if (registration.getUserId() != null && registrationIds != null) {
            // 更新操作
            boolean isUpdated = updateByUserId(registration);

            if (materials != null) {
                materials.setRegistrationId(registrationIds);
                submissionMaterialService.updateOrInsert(materials);
            }
            if (isSubmit) {
                return Result.success("提交成功");
            }
            return Result.success(isUpdated ? "更新成功" : "无需更新");
        } else {
            // 新增操作
            String registrationId = saveMy(registration);
            if (materials != null) {
                materials.setRegistrationId(registrationId);
                submissionMaterialService.save(materials);
            }
            if (isSubmit) {
                return Result.success("提交成功");
            }
            return Result.success("保存成功");
        }
    }

    @Override
    public IPage<Map<String, Object>> getRegistrationsWithMaterialsByCondition(Page<Map<String, Object>> page, RegistrationMaterialQueryDTO query) {
        return this.baseMapper.selectRegistrationsWithMaterialsByCondition(page, query);
    }

    @Override
    public boolean updateRegistrationAndMaterials(String registrationId, Integer status,String reasonForReturn) {
        boolean result = true;

        // 1. 更新报名状态
        Registrations registration = new Registrations();
        registration.setRegistrationId(registrationId);
        registration.setStatus(status);
        if (reasonForReturn!=null){
            registration.setReasonForReturn(reasonForReturn);
        }
        if (registrationsMapper.updateById(registration)==0) {
            result = false;
        }

        // 2. 更新材料状态（可能有多条记录，但通常每条报名对应一条材料）
        QueryWrapper<SubmissionMaterials> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("registration_id", registrationId);

        SubmissionMaterials material = new SubmissionMaterials();
        material.setSubmissionStatus(status);

        if (!submissionMaterialService.update(material, queryWrapper)) {
            result = false;
        }

        return result;
    }

    @Override
    public Registrations getByUserId(String userId) {
        return registrationsMapper.getByUserId(userId);
    }

    @Override
    public RegistrationWithMaterialsDTO getByAll(String userId) {
        return registrationsMapper.getAll(userId);
    }

    /**
     * 根据 user_id 更新报名信息
     */
    public boolean updateByUserId(Registrations registration) {
        QueryWrapper<Registrations> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", registration.getUserId());
        return this.update(registration, queryWrapper);
    }

    /**
     * 保存报名信息并返回主键
     */
    public String saveMy(Registrations registration) {
        this.save(registration);
        return registration.getRegistrationId();
    }

    @Override
    public boolean updateById(Registrations registration) {
        int rows = registrationsMapper.updateById(registration);
        return rows > 0;
    }
}




