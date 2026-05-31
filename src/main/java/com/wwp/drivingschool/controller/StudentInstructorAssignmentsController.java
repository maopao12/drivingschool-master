package com.wwp.drivingschool.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wwp.drivingschool.common.Result;
import com.wwp.drivingschool.enums.StatusCode;
import com.wwp.drivingschool.pojo.dto.AssignInstructorDTO;
import com.wwp.drivingschool.pojo.dto.InstructorUserQueryDTO;
import com.wwp.drivingschool.pojo.dto.UpdateAssignmentStatusDTO;
import com.wwp.drivingschool.pojo.dto.UserInfoDTO;
import com.wwp.drivingschool.service.StudentInstructorAssignmentsService;
import com.wwp.drivingschool.service.UsersService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * @author wwp
 */
@Tag(name = "学院与教练分配")
@RestController
@RequiredArgsConstructor
@RequestMapping("/student_instructor_assignments")
public class StudentInstructorAssignmentsController {

    private final StudentInstructorAssignmentsService studentInstructorAssignmentsService;
    private final UsersService userService;

    @Operation(summary = "为学员分配教练")
    @PostMapping("/assign")
    public Result assignInstructor(@RequestBody AssignInstructorDTO dto) {
        System.out.println(dto.getUserId()+" "+dto.getInstructorId());
        try {
            boolean isSuccess = studentInstructorAssignmentsService.assignInstructor(dto.getUserId(), dto.getInstructorId());
            return isSuccess ? Result.success("分配成功") : Result.error("分配失败");
        } catch (Exception e) {
            return Result.error("分配异常: " + e.getMessage());
        }
    }


    @Operation(summary ="根据分配记录id更新分配表的status 状态")
    @PostMapping("/updateStatus")
    public Result updateAssignmentStatus(@RequestBody UpdateAssignmentStatusDTO dto) {
        try {
            boolean isSuccess = studentInstructorAssignmentsService.updateStatusById(dto.getAssignmentId(), dto.getStatus());
            return isSuccess ? Result.success("状态更新成功") : Result.error("状态更新失败");
        } catch (Exception e) {
            return Result.error( "更新异常: " + e.getMessage());
        }
    }

    @Operation(summary = "根据教练ID查询学员信息（分页模糊查询）")
    @PostMapping("/list")
    public Result listUsersByInstructor(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String keyword,
            @RequestParam String instructorId) {

        try {
            InstructorUserQueryDTO dto = new InstructorUserQueryDTO();
            dto.setPage(page);
            dto.setSize(size);
            dto.setKeyword(keyword);
            dto.setInstructorId(instructorId);
            Page<UserInfoDTO> result = userService.getUsersByInstructorId(dto);
            return Result.success(result);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @Operation(summary = "根据教练ID和学生姓名查询学员请求信息（分页模糊查询）")
    @GetMapping("/instructor_student")
    public Result getRegistrations(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Integer status,
            @RequestParam String instructorId) {

        try {
            return studentInstructorAssignmentsService.getRegistrations(page,size,name,status,instructorId);
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_QUERY_FAILED, e.getMessage());
        }

    }

    @Operation(summary = "根据报名ID查询学员请求信息（分页模糊查询）")
    @GetMapping("/user_instructor")
    public Result getOneInstructor(
            @RequestParam String registrationId) {

        try {
            return studentInstructorAssignmentsService.getOneInstructor(registrationId);
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_QUERY_FAILED, e.getMessage());
        }

    }
}
