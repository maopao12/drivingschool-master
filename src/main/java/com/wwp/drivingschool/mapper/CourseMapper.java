package com.wwp.drivingschool.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.wwp.drivingschool.pojo.Course;
import com.wwp.drivingschool.pojo.dto.CourseDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
* @author Administrator
* @description 针对表【course(课程信息表)】的数据库操作Mapper
* @createDate 2025-05-16 14:56:52
* @Entity com.wwp.drivingschool.pojo.Course
*/
@Mapper
public interface CourseMapper extends BaseMapper<Course> {

    void insertCourse(@Param("dto") CourseDTO dto);

    void updateStatusById(@Param("course") Course course);

    @Select("SELECT id FROM course WHERE name = #{courseName}")
    Long selectIdByName(@Param("courseName") String courseName);
}




