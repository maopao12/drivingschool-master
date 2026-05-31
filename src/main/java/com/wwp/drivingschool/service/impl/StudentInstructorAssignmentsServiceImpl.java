package com.wwp.drivingschool.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wwp.drivingschool.common.Result;
import com.wwp.drivingschool.mapper.InstructorsMapper;
import com.wwp.drivingschool.mapper.RegistrationsMapper;
import com.wwp.drivingschool.mapper.StudentInstructorAssignmentsMapper;
import com.wwp.drivingschool.pojo.Instructors;
import com.wwp.drivingschool.pojo.Registrations;
import com.wwp.drivingschool.pojo.StudentInstructorAssignments;
import com.wwp.drivingschool.pojo.vo.AssignmentVO;
import com.wwp.drivingschool.service.StudentInstructorAssignmentsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
* @author Administrator
* @description 针对表【student_instructor_assignments(学员与教练分配表)】的数据库操作Service实现
* @createDate 2025-05-15 14:16:23
*/
@Service
@RequiredArgsConstructor
public class StudentInstructorAssignmentsServiceImpl extends ServiceImpl<StudentInstructorAssignmentsMapper, StudentInstructorAssignments>
    implements StudentInstructorAssignmentsService{

    private final RegistrationsMapper registrationMapper;
    private final StudentInstructorAssignmentsMapper assignmentMapper;
    private final InstructorsMapper instructorsMapper;

    @Override
    public boolean assignInstructor(String userId, String instructorId) {
        // Step 1: 获取用户最新的报名记录
        Registrations latestRegistration = registrationMapper.selectOne(
                new QueryWrapper<Registrations>()
                        .eq("user_id", userId)
                        .orderByDesc("registration_date")
                        .last("LIMIT 1")
        );

        if (latestRegistration == null) {
            throw new RuntimeException("用户未找到报名信息");
        }

        String registrationId = latestRegistration.getRegistrationId();

        // Step 2: 检查该报名记录是否已绑定教练
        StudentInstructorAssignments existing = assignmentMapper.selectOne(
                new QueryWrapper<StudentInstructorAssignments>()
                        .eq("registration_id", registrationId)
        );

        if (existing != null) {
            throw new RuntimeException("该学员已绑定教练，不可重复绑定");
        }

        // Step 3: 插入新的教练绑定记录
        StudentInstructorAssignments assignment = new StudentInstructorAssignments();
        assignment.setRegistrationId(registrationId);
        assignment.setInstructorId(instructorId);
        assignment.setStatus(1); // 设置为待确认或已确认状态，根据业务需求调整
        int rows = assignmentMapper.insert(assignment);

        return rows > 0;
    }

    @Override
    public boolean updateStatusById(Integer assignmentId, Integer status) {
        StudentInstructorAssignments assignment = new StudentInstructorAssignments();
        assignment.setAssignmentId(assignmentId);
        assignment.setStatus(status);
        //如果接受就更改status为2，拒绝就删除该条记录
        if(status!=2){
            int rows = assignmentMapper.deleteById(assignmentId);
            return rows > 0;
        }
        int rows = assignmentMapper.updateById(assignment);
        return rows > 0;
    }

    @Override
    public Result getRegistrations(Integer page, Integer size, String name, Integer status, String instructorId) {

        System.out.println("page: " + page + ", size: " + size + ", name: " + name + ", status: " + status + ", instructorId: " + instructorId);
        Page<Registrations> registrationsPage = new Page<>(page, size);

        IPage<AssignmentVO> assignmentVOIPage = registrationMapper.selectRegistrations(
                registrationsPage, name, status, instructorId);


        return Result.success(assignmentVOIPage);
    }

    @Override
    public Result getOneInstructor(String registrationId) {
         StudentInstructorAssignments assignments = assignmentMapper.selectOne(
                new QueryWrapper<StudentInstructorAssignments>()
                       .eq("registration_id", registrationId).eq("status", 2)
        );
         if (assignments == null) {
             return Result.error("未找到该学员的分配信息");
         }else{
             Instructors instructor = instructorsMapper.selectById(assignments.getInstructorId());
             return Result.success(instructor);
         }
    }
}




