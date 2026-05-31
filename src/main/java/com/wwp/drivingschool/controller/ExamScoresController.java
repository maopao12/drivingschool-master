package com.wwp.drivingschool.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wwp.drivingschool.common.Result;
import com.wwp.drivingschool.enums.StatusCode;
import com.wwp.drivingschool.mapper.ExamScoresMapper;
import com.wwp.drivingschool.pojo.ExamScores;
import com.wwp.drivingschool.pojo.dto.StudentExamQueryDTO;
import com.wwp.drivingschool.pojo.vo.StudentExamVO;
import com.wwp.drivingschool.service.ExamScoresService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

/**
 * @author yzz
 */
@Tag( name = "学员考试成绩表 ")
@RestController
@RequiredArgsConstructor
@RequestMapping("/exam_scores")
public class ExamScoresController {

    private final ExamScoresService examScoresService;

    private final ExamScoresMapper examScoresMapper;

    @Operation(summary = "新增考试成绩表")
    @PostMapping("/add")
    public Result add(@RequestBody ExamScores examScores) {
        try {
            examScoresService.add(examScores);
            return Result.success("新增成功");
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_INSERT_FAILED, e.getMessage());
        }

    }

    @Operation(summary = "查询考试成绩表(根据教练ID查询该教练下的学生的考试成绩)")
    @GetMapping("/instructor")
    public Result getByInstructorId(
         @RequestParam String instructorId,
         @RequestParam(defaultValue = "1") int page,
         @RequestParam(defaultValue = "10") int size
    ) {
        try {
            return examScoresService.getByInstructorId(instructorId,page,size);
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_QUERY_FAILED, e.getMessage());
        }
    }

    @Operation(summary = "根据教练ID查询学员及考试成绩（分页 + 模糊查询）")
    @PostMapping("/list")
    public Result listStudentExamsByInstructor(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String keyword,
            @RequestParam String instructorId) {

        try {
            StudentExamQueryDTO dto = new StudentExamQueryDTO();
            dto.setPage(page);
            dto.setSize(size);
            dto.setKeyword(keyword);
            dto.setInstructorId(instructorId);

            Page<StudentExamVO> result = examScoresService.getStudentExamsByInstructor(dto);
            return Result.success(result);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @Operation(summary = "查询考试成绩表(根据学生姓名查询该学生的考试成绩)")
    @GetMapping("/admin")
    public Result getByName(
            @RequestParam(defaultValue = "") String name,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            String subject,
            String status,
            @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate startDate,
            @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate endDate)
    {
        try {
            System.out.println(startDate);
            System.out.println(endDate);
            return examScoresService.getByName(name,page,size,subject,status,startDate,endDate);
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_QUERY_FAILED, e.getMessage());
        }
    }

    @Operation(summary = "根据报名编号和科目查询考试成绩")
    @GetMapping("/search")
    public Result searchExamScores(
            @RequestParam String registrationId,
            @RequestParam(required = false) String subject) {
        try {
            System.out.println(registrationId+subject);
            List<ExamScores> result = examScoresService.getExamScoresByRegistrationIdAndSubject(registrationId, subject);
            return Result.success(result);
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_QUERY_FAILED, e.getMessage());
        }
    }
}
