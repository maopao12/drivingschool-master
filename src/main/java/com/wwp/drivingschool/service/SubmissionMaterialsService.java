package com.wwp.drivingschool.service;

import com.wwp.drivingschool.pojo.Registrations;
import com.wwp.drivingschool.pojo.SubmissionMaterials;
import com.baomidou.mybatisplus.extension.service.IService;
import org.apache.ibatis.annotations.Param;

/**
* @author Administrator
* @description 针对表【submission_materials(学员提交的报名材料表)】的数据库操作Service
* @createDate 2025-04-16 17:36:29
*/
public interface SubmissionMaterialsService extends IService<SubmissionMaterials> {

    boolean submitMaterial(SubmissionMaterials material);

    void updateOrInsert(SubmissionMaterials materials);


}
