package com.wwp.drivingschool.pojo.vo;

import lombok.Data;

import java.util.List;

/**
 * @author ${王遗芃}
 * @date 2025/6/3 16:45
 */
@Data
public class InstructorRankingVO {
    /**
     * 教练id
     */
    private String instructorId;

    /**
     * 教练姓名
     */
    private String name;

    /**
     * 头像url
     */
    private String avatarUrl;

    /**
     * 教龄
     */
    private Integer seniority;

    /**
     * 驾照类型
     */
    private String licenseType;

    /**
     * 平均评分
     */
    private Double avgRating;

    /**
     * 评论总数
     */
    private Integer reviewCount;

    /**
     * 所有评论内容
     */
    private List<ReviewVO> reviews;

}
