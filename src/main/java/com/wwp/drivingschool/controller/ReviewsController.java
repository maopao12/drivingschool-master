package com.wwp.drivingschool.controller;

import com.wwp.drivingschool.common.Result;
import com.wwp.drivingschool.enums.StatusCode;
import com.wwp.drivingschool.pojo.dto.ReviewDTO;
import com.wwp.drivingschool.pojo.vo.InstructorRankingVO;
import com.wwp.drivingschool.pojo.vo.ReviewVO;
import com.wwp.drivingschool.service.InstructorsService;
import com.wwp.drivingschool.service.ReviewsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author ${王遗芃}
 * @date 2025/6/3 10:11
 */
@Tag(name = "评论")
@RestController
@RequiredArgsConstructor
@RequestMapping("/reviews")
public class ReviewsController {

    private  final ReviewsService reviewService;
    private  final InstructorsService instructorService;

    @Operation(summary = "学员评价教练")
    @PostMapping("/review")
    public Result addReview(
            @RequestBody ReviewDTO reviewDTO) {
        try {
            reviewService.addReview( reviewDTO);
            return Result.success("评论成功");
        } catch (IllegalArgumentException e) {
            return Result.of(StatusCode.DATA_INSERT_FAILED, e.getMessage());
        }
    }

    @Operation(summary = "根据 review_id 删除评论")
    @DeleteMapping("/review/{reviewId}")
    public Result deleteReview(@PathVariable String reviewId) {
        try {
            boolean success = reviewService.removeById(reviewId);
            if (success) {
                return Result.success("删除成功");
            } else {
                return Result.of(StatusCode.DATA_DELETE_FAILED, "评论不存在或已被删除");
            }
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_DELETE_FAILED, "删除失败: " + e.getMessage());
        }
    }

    @Operation(summary = "根据 instructor_id 查询对应所有评论")
    @GetMapping("/instructor/{instructorId}")
    public Result getReviewsByInstructor(
            @PathVariable String instructorId) {
        try {
            List<ReviewVO> reviews = reviewService.getReviewsByInstructorId(instructorId);
            return Result.success(reviews);
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_QUERY_FAILED, e.getMessage());
        }
    }

    @Operation(summary = "返回教练信息、平均评分、评论总数和所有评论内容，按评分从高到低排序")
    @GetMapping("/rankings")
    public Result getInstructorRankings() {
        try {
            List<InstructorRankingVO> rankings = instructorService.getInstructorRankings();
            return Result.success(rankings);
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_QUERY_FAILED, e.getMessage());
        }
    }
}
