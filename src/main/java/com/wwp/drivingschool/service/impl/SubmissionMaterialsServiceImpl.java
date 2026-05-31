package com.wwp.drivingschool.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wwp.drivingschool.pojo.SubmissionMaterials;
import com.wwp.drivingschool.service.SubmissionMaterialsService;
import com.wwp.drivingschool.mapper.SubmissionMaterialsMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
* @author Administrator
* @description 针对表【submission_materials(学员提交的报名材料表)】的数据库操作Service实现
* @createDate 2025-04-16 17:36:29
*/
@Service
@RequiredArgsConstructor
public class SubmissionMaterialsServiceImpl extends ServiceImpl<SubmissionMaterialsMapper, SubmissionMaterials>
    implements SubmissionMaterialsService{

    private final SubmissionMaterialsMapper submissionMaterialsMapper;
    @Override
    public boolean submitMaterial(SubmissionMaterials material) {
        return submissionMaterialsMapper.submitMaterial(material);
    }

    @Override
    public void updateOrInsert(SubmissionMaterials materials) {
        // 检查是否存在记录
        SubmissionMaterials existing = submissionMaterialsMapper.selectByRegistrationId(materials.getRegistrationId());

        if (existing != null) {
            // 更新记录
            materials.setMaterialId(existing.getMaterialId());
            submissionMaterialsMapper.updateById(materials);
        } else {
            // 插入新记录
            submissionMaterialsMapper.insert(materials);
        }
    }
}




