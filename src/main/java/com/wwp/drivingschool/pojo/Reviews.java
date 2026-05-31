package com.wwp.drivingschool.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import java.util.UUID;

import lombok.Data;

/**
 * 学员对教练的评论表
 * @TableName reviews
 */
@TableName(value ="reviews")
@Data
public class Reviews {
    /**
     * 评论唯一标识符 (UUID)
     */
    @TableId(value = "review_id", type = IdType.NONE)
    private String reviewId = UUID.randomUUID().toString();

    /**
     * 评论用户的ID
     */
    private String userId;

    /**
     * 被评论的教练ID
     */
    private String instructorId;

    /**
     * 评分（1-5分）
     */
    private Integer rating;

    /**
     * 评论内容（可选）
     */
    private String comment;

    /**
     * 评论时间
     */
    private LocalDateTime createdAt;

}