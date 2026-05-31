package com.wwp.drivingschool.pojo.dto;

import lombok.Data;

/**
 * @author ${王遗芃}
 * @date 2025/6/3 10:12
 */
@Data
public class ReviewDTO {
    /**
     * 教练Id
     */
    private String instructorId;

     /**
     * 用户Id
     */
      private String userId;

    /**
     * 评分
     */
    private Integer rating;

    /**
     * 评论
     */
    private String comment;
}
