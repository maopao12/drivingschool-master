package com.wwp.drivingschool.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wwp.drivingschool.common.Result;
import com.wwp.drivingschool.enums.StatusCode;
import com.wwp.drivingschool.mapper.UserCourseMapper;
import com.wwp.drivingschool.pojo.Course;
import com.wwp.drivingschool.pojo.dto.CourseDTO;
import com.wwp.drivingschool.service.CourseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * @author ${王遗芃}
 * @date 2025/5/16 15:04
 */
@Tag(name = "课程信息")
@RestController
@RequiredArgsConstructor
@RequestMapping("/course")
public class CourseController {

    private final CourseService courseService;
    private final UserCourseMapper userCourseMapper;

    @Operation(summary = "分页模糊查询课程信息,学员界面,只查询上架课程")
    @GetMapping("/course/page")
    public Result getCoursesPage(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String name) {
        try {
            Page<Course> page = courseService.getCoursesPage(pageNum, pageSize, name);
            return Result.success(page);
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_QUERY_FAILED, e.getMessage());
        }
    }

    @Operation(summary = "分页模糊查询课程信息,管理员调用（支持根据 name 和 status 查询）")
    @GetMapping("/course/pageQuery")
    public Result pageQueryCourses(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Integer status) {
        try {
            Page<Course> page = courseService.pageQueryCourses(pageNum, pageSize, name, status);
            return Result.success(page);
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_QUERY_FAILED, e.getMessage());
        }
    }

    @Operation(summary = "新增课程信息(管理员）")
    @PostMapping("/course/add")
    public Result addCourse(@RequestBody CourseDTO dto) {
        try {
            courseService.addCourse(dto);
            return Result.success("新增课程成功");
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_INSERT_FAILED, e.getMessage());
        }
    }

    @Operation(summary = "根据课程ID修改课程状态,对应字段为空则不修改,管理员")
    @PostMapping("/course/updateStatus")
    public Result updateCourseStatus(@RequestBody Course course) {
        try {
            courseService.updateCourseStatus(course);
            return Result.success("状态更新成功");
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_UPDATE_FAILED, e.getMessage());
        }
    }

    @Operation(summary = "根据课程ID查询课程状态")
    @GetMapping("/{id}")
    public Result getCourseById(@PathVariable Long id) {
        Course course = courseService.getById(id);
        if (course == null) {
            return Result.error("课程不存在");
        }
        return Result.success(course);
    }

    @Operation(summary = "根据课程ID删除课程")
    @DeleteMapping("/{id}")
    public Result deleteCourse(@PathVariable Long id) {
        int userCourseCount = userCourseMapper.countByCourseId(id);
        if (userCourseCount > 0) {
            return Result.error("该课程已被用户学习，无法删除");
        }
        boolean success = courseService.deleteCourseById(id);
        if (success) {
            return Result.success("删除成功");
        } else {
            return Result.error("删除失败或记录不存在");
        }
    }
}
