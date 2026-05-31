package com.wwp.drivingschool.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 学员学习进度表
 * @TableName learning_progress
 */
@TableName(value = "learning_progress")
@Data
public class LearningProgress {
    /**
     * 进度ID
     */
    @TableId(type = IdType.AUTO)
    private Integer progressId;

    /**
     * 关联的报名编号
     */
    @TableField("registration_id")
    private String registrationId;

    /**
     * 课程名称
     */
    @TableField("course_name")
    private String courseName;

    /**
     * 已完成学时
     */
    @TableField("completed_hours")
    private Integer completedHours;

    /**
     * 总学时
     */
    @TableField("total_hours")
    private Integer totalHours;

    /**
     * 最后更新时间
     */
    @TableField("last_updated")
    private Date lastUpdated;
}