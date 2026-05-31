package com.wwp.drivingschool.controller;

import com.wwp.drivingschool.common.Result;
import com.wwp.drivingschool.enums.StatusCode;
import com.wwp.drivingschool.pojo.CourseLesson;
import com.wwp.drivingschool.pojo.dto.CourseLessonDTO;
import com.wwp.drivingschool.pojo.dto.CourseLessonUpdateDTO;
import com.wwp.drivingschool.service.CourseLessonService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author ${王遗芃}
 * @date 2025/5/16 16:29
 */
@Tag(name = "课程内容")
@RestController
@RequiredArgsConstructor
@RequestMapping("/course_lesson")
public class CourseLessonController {

    private final CourseLessonService courseLessonService;

    @Operation(summary = "根据章节ID查询所有课时内容（不分页）")
    @GetMapping("/lesson/list")
    public Result listLessonsByChapterId(@RequestParam Long chapterId) {
        try {
            List<CourseLesson> lessons = courseLessonService.getLessonsByChapterId(chapterId);
            return Result.success(lessons);
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_QUERY_FAILED, e.getMessage());
        }
    }

    @Operation(summary = "根据ID删除课时信息（管理员）")
    @DeleteMapping("/lesson/delete")
    public Result deleteLessonById(@RequestParam("id") Long id) {
        try {
            courseLessonService.deleteLessonById(id);
            return Result.success("删除成功");
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_DELETE_FAILED, e.getMessage());
        }
    }

    @Operation(summary = "新增课时信息（管理员）")
    @PostMapping("/lesson/add")
    public Result addCourseLesson(@RequestBody CourseLessonDTO dto) {
        try {
            courseLessonService.addCourseLesson(dto);
            return Result.success("新增课时成功");
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_INSERT_FAILED, e.getMessage());
        }
    }

    @Operation(summary = "根据ID修改课时信息（管理员）")
    @PutMapping("/lesson/update")
    public Result updateCourseLesson(@RequestBody CourseLessonUpdateDTO dto) {
        try {
            courseLessonService.updateCourseLesson(dto);
            return Result.success("修改成功");
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_UPDATE_FAILED, e.getMessage());
        }
    }
}
