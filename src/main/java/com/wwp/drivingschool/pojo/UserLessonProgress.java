package com.wwp.drivingschool.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 用户课时学习进度表
 * @TableName user_lesson_progress
 */
@TableName(value ="user_lesson_progress")
@Data
public class UserLessonProgress {
    /**
     * 主键
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 用户ID
     */
    private String userId;

    /**
     * 课时ID
     */
    private Long lessonId;

    /**
     * 已观看时长（秒）
     */
    private Integer watchedDuration;

    /**
     * 是否完成 (0:否, 1:是)
     */
    private Integer isCompleted;

    /**
     * 最后一次学习时间
     */
    private LocalDateTime lastWatchedTime;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}