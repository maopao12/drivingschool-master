package com.wwp.drivingschool.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 用户课程关系表
 * @TableName user_course
 */
@TableName(value ="user_course")
@Data
public class UserCourse {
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
     * 课程ID
     */
    private Long courseId;

    /**
     * 状态 (0:未开始, 1:学习中, 2:已完成)
     */
    private Integer status;

    /**
     * 进度百分比
     */
    private BigDecimal progress;

    /**
     * 开始学习时间
     */
    private LocalDateTime startTime;

    /**
     * 完成时间
     */
    private LocalDateTime finishTime;

    /**
     * 记录创建时间
     */
    private LocalDateTime createTime;
}