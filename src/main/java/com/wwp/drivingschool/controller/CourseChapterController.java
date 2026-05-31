package com.wwp.drivingschool.controller;

import com.wwp.drivingschool.common.Result;
import com.wwp.drivingschool.enums.StatusCode;
import com.wwp.drivingschool.pojo.CourseChapter;
import com.wwp.drivingschool.pojo.dto.CourseChapterDTO;
import com.wwp.drivingschool.pojo.dto.CourseChapterUpdateDTO;
import com.wwp.drivingschool.service.CourseChapterService;
import io.swagger.annotations.ApiOperation;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author ${王遗芃}
 * @date 2025/5/16 15:47
 */
@Tag(name = "课程章节")
@RestController
@RequiredArgsConstructor
@RequestMapping("/course_chapter")
public class CourseChapterController {

    private final CourseChapterService chapterService;

    @ApiOperation("根据course_id查询对应课程章节")
    @GetMapping
    public Result getAllChapters(@RequestParam String courseId) {
        if (courseId == null || courseId.trim().isEmpty()) {
            return Result.of(StatusCode.BAD_REQUEST, "课程ID不能为空");
        }
        try {
            List<CourseChapter> chapters = chapterService.getAllChapters(courseId);
            return Result.success(chapters);
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_QUERY_FAILED, e.getMessage());
        }
    }

    @Operation(summary = "新增课程章节信息（管理员）")
    @PostMapping("/chapter/add")
    public Result addCourseChapter(@RequestBody CourseChapterDTO dto) {
        try {
            chapterService.addCourseChapter(dto);
            return Result.success("新增章节成功");
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_INSERT_FAILED, e.getMessage());
        }
    }

    @Operation(summary = "根据ID修改课程章节信息（管理员）")
    @PostMapping("/chapter/update")
    public Result updateCourseChapter(@RequestBody CourseChapterUpdateDTO dto) {
        try {
            chapterService.updateCourseChapter(dto);
            return Result.success("修改章节成功");
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_UPDATE_FAILED, e.getMessage());
        }
    }

    @Operation(summary = "根据ID删除课程章节（管理员）")
    @DeleteMapping("/chapter/delete")
    public Result deleteCourseChapterById(@RequestParam("id") Long id) {
        try {
            chapterService.deleteChapterById(id);
            return Result.success("删除成功");
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_DELETE_FAILED, e.getMessage());
        }
    }
}
