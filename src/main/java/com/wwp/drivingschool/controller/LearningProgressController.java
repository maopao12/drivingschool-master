package com.wwp.drivingschool.controller;

import com.wwp.drivingschool.common.Result;
import com.wwp.drivingschool.enums.CourseEnum;
import com.wwp.drivingschool.enums.StatusCode;
import com.wwp.drivingschool.mapper.LearningProgressMapper;
import com.wwp.drivingschool.pojo.LearningProgress;
import com.wwp.drivingschool.pojo.vo.LearningProgressVO;
import com.wwp.drivingschool.service.LearningProgressService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author yzz
 */
@Tag( name = "学员学习进度表" )
@RestController
@RequiredArgsConstructor
@RequestMapping("/learning_progress")
public class LearningProgressController {

    private final LearningProgressService learningProgressService;

    private final LearningProgressMapper learningProgressMapper;

    @Operation(summary = "新增学习进度表")
    @PostMapping("/add")
    public Result add(@RequestBody LearningProgress learningProgress) {
        try {
            learningProgressService.add(learningProgress);
            return Result.success("新增成功");
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_INSERT_FAILED, e.getMessage());
        }

    }

    @Operation(summary = "查询学习进度表(根据教练ID查询该教练下的学生的学习进度)")
    @GetMapping("/instructor")
    public Result getByInstructorId(
            @RequestParam String instructorId,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        try {
            return learningProgressService.getByInstructorId(instructorId,page,size);
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_QUERY_FAILED, e.getMessage());
        }
    }

    @Operation(summary = "查询学习进度表(根据学生姓名查询该学生的学习进度)")
    @GetMapping("/admin")
    public Result getByName(
            @RequestParam String name,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam String courseName,
            @RequestParam String status
    ) {
        try {
            return learningProgressService.getByName(name,page,size,courseName,status);
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_QUERY_FAILED, e.getMessage());
        }
    }

    @Operation(summary = "添加学习时长并更新课程状态（若已学完）为已完成")
    @PostMapping("/add-update-hours")
    public Result addLearningHours(@RequestParam String userId, @RequestParam int hours,@RequestParam String courseName) {
        try {
             return learningProgressService.addLearningHours(userId, hours,courseName);
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_QUERY_FAILED, e.getMessage());
        }
    }

    @Operation(summary = "获取所有课程名称及对应学时")
    @GetMapping("/course/list")
    public Result getAllCourses() {
        try {
            List<Map<String, Object>> courseList = new ArrayList<>();
            for (CourseEnum course : CourseEnum.values()) {
                Map<String, Object> courseMap = new HashMap<>();
                courseMap.put("courseName", course.getCourseName());
                courseMap.put("totalHours", course.getTotalHours());
                courseList.add(courseMap);
            }
            return Result.success(courseList);
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_QUERY_FAILED, e.getMessage());
        }
    }

    @Operation(summary = "根据 registration_id 获取完整学习进度（含科目一至科目四）")
    @GetMapping("/full")
    public Result getFullLearningProgress(
            @RequestParam String registrationId) {
        try {
            List<LearningProgressVO> progressList = learningProgressService.getFullProgressByRegistrationId(registrationId);
            return Result.success(progressList);
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_QUERY_FAILED,"查询失败：" + e.getMessage());
        }
    }

    @Operation(summary = "新增或更新学习进度")
    @PostMapping("/save-or-update")
    public Result saveOrUpdate(
            @RequestParam String registrationId,
            @RequestParam String courseName,
            @RequestParam Integer addHours) {
        try {
            boolean success = learningProgressService.saveOrUpdateProgress(registrationId, courseName, addHours);
            return Result.success(success);
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_UPDATE_FAILED,"操作失败：" + e.getMessage());
        }
    }
}
