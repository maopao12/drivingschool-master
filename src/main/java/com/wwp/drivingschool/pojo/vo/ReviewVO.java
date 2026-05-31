package com.wwp.drivingschool.pojo.vo;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author ${王遗芃}
 * @date 2025/6/3 10:37
 */
@Data
public class ReviewVO {
    /**
     *  评论id
     */
    private String reviewId;

    /**
     *  学员昵称
     */
    private String username;

    /**
     * 评分
     */
    private Integer rating;

    /**
     *  评论
     */
    private String comment;

    /**
     * 评论时间
     */
    private LocalDateTime createdAt;
}
