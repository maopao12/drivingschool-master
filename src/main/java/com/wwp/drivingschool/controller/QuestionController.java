package com.wwp.drivingschool.controller;

import com.wwp.drivingschool.common.Result;
import com.wwp.drivingschool.enums.StatusCode;
import com.wwp.drivingschool.pojo.Question;
import com.wwp.drivingschool.service.QuestionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag( name = "试题" )
@RestController
@RequestMapping("/questions")
public class QuestionController {
    @Autowired
    private QuestionService questionService;

    // 增
    @PostMapping
    public Result createQuestion(@RequestBody Question questionDTO) {
        return questionService.saveQuestion(questionDTO);
    }

    // 删
    @DeleteMapping("/{questionId}")
    public Result deleteQuestion(@PathVariable Integer questionId) {
        return questionService.deleteQuestionById(questionId);
    }

    // 改
    @PutMapping("/{questionId}")
    public Result updateQuestion(@PathVariable Integer questionId, @RequestBody Question questionDTO) {
        questionDTO.setQuestionId(questionId);
        return questionService.updateQuestion(questionDTO);
    }

    // 查单个
    @GetMapping("/{questionId}")
    public Result getQuestion(@PathVariable Integer questionId) {
        return questionService.getQuestionById(questionId);
    }

    // 随机查五个
    @GetMapping("/random")
    public Result getRandomQuestions() {
        return questionService.getRandomQuestions();
    }

    @Operation(summary = "获取全部试题信息")
    @GetMapping("/all")
    public Result getAllQuestions() {
        try {
            List<Question> questionList = questionService.getAllQuestions();
            return Result.success(questionList);
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_QUERY_FAILED, "试题查询失败：" + e.getMessage());
        }
    }

    @Operation(summary = "获取前五道试题")
    @GetMapping("/first-five")
    public Result getFirstFiveQuestions() {
        try {
            List<Question> questions = questionService.getFirstNQuestions(5);
            return Result.success(questions);
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_QUERY_FAILED, "查询失败：" + e.getMessage());
        }
    }

    @Operation(summary = "获取前十道试题")
    @GetMapping("/first-ten")
    public Result getFirstFourQuestions() {
        try {
            List<Question> questions = questionService.getFirstNQuestions(10);
            return Result.success(questions);
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_QUERY_FAILED, "查询失败：" + e.getMessage());
        }
    }
}