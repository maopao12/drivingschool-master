package com.wwp.drivingschool.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.wwp.drivingschool.common.Result;
import com.wwp.drivingschool.pojo.Registrations;
import com.wwp.drivingschool.pojo.dto.RegistrationMaterialQueryDTO;
import com.wwp.drivingschool.pojo.dto.RegistrationWithMaterialsDTO;

import java.util.Map;

/**
* @author Administrator
* @description 针对表【registrations(学员报名信息表)】的数据库操作Service
* @createDate 2025-04-16 17:50:43
*/
public interface RegistrationsService extends IService<Registrations> {

    boolean submitRegistration(String registrationId);

    Result saveRegistrationAndMaterials(RegistrationWithMaterialsDTO dto);

    IPage<Map<String, Object>> getRegistrationsWithMaterialsByCondition(Page<Map<String, Object>> page, RegistrationMaterialQueryDTO query);

    boolean updateRegistrationAndMaterials(String registrationId, Integer status,String reasonForReturn);

    Registrations getByUserId(String userId);

    RegistrationWithMaterialsDTO getByAll(String userId);
}
