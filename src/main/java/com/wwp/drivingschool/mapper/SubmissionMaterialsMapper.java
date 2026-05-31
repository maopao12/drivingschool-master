package com.wwp.drivingschool.mapper;

import com.wwp.drivingschool.pojo.SubmissionMaterials;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

/**
* @author Administrator
* @description 针对表【submission_materials(学员提交的报名材料表)】的数据库操作Mapper
* @createDate 2025-04-16 17:36:29
* @Entity com.wwp.drivingschool.pojo.SubmissionMaterials
*/
@Mapper
public interface SubmissionMaterialsMapper extends BaseMapper<SubmissionMaterials> {

    @Update("update submission_materials set submission_status = 1 where material_id = #{materialId}")
    boolean submitMaterial(SubmissionMaterials material);

    @Select("SELECT * FROM submission_materials WHERE registration_id = #{registrationId}")
    SubmissionMaterials selectByRegistrationId(String registrationId);
}




