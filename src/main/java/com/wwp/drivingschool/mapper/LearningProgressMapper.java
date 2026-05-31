package com.wwp.drivingschool.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wwp.drivingschool.pojo.LearningProgress;
import com.wwp.drivingschool.pojo.vo.LearningProgressVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface LearningProgressMapper extends BaseMapper<LearningProgress> {

    IPage<LearningProgressVO> selectProgress(Page<LearningProgress> page,
                                                 @Param("userName") String userName,
                                                 @Param("courseName") String courseName,
                                                 @Param("status") Integer status);

    @Update("UPDATE learning_progress SET completed_hours = #{newCompletedHours} WHERE registration_id = #{registrationId} AND course_name = #{courseName}")
    void updateCompletedHours(@Param("registrationId")String registrationId,@Param("courseName")String courseName, @Param("newCompletedHours")int newCompletedHours);

    @Select("SELECT * FROM learning_progress WHERE registration_id = #{registrationId} AND course_name = #{courseName}")
    LearningProgress selectByRegistrationIdAndCourseName(@Param("registrationId")String registrationId, @Param("courseName")String courseName);

    List<LearningProgressVO> getFullProgressByRegistrationId(@Param("registrationId") String registrationId);
}
