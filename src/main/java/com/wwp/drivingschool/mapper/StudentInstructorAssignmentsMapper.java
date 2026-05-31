package com.wwp.drivingschool.mapper;

import com.wwp.drivingschool.pojo.StudentInstructorAssignments;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
* @author Administrator
* @description 针对表【student_instructor_assignments(学员与教练分配表)】的数据库操作Mapper
* @createDate 2025-05-15 14:16:23
* @Entity com.wwp.drivingschool.pojo.StudentInstructorAssignments
*/
@Mapper
public interface StudentInstructorAssignmentsMapper extends BaseMapper<StudentInstructorAssignments> {

}




