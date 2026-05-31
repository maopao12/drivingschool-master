package com.wwp.drivingschool.service;

import com.wwp.drivingschool.common.Result;
import com.wwp.drivingschool.pojo.StudentInstructorAssignments;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author Administrator
* @description 针对表【student_instructor_assignments(学员与教练分配表)】的数据库操作Service
* @createDate 2025-05-15 14:16:23
*/
public interface StudentInstructorAssignmentsService extends IService<StudentInstructorAssignments> {

    boolean assignInstructor(String userId, String instructorId);

    boolean updateStatusById(Integer assignmentId, Integer status);

    Result getRegistrations(Integer page, Integer size, String name, Integer status, String instructorId);

    Result getOneInstructor(String registrationId);
}
