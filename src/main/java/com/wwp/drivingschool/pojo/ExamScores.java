package com.wwp.drivingschool.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

/**
 * 学员考试成绩表
 * @TableName exam_scores
 */
@TableName(value = "exam_scores")
@Data
public class ExamScores {
    /**
     * 成绩ID
     */
    @TableId(type = IdType.AUTO)
    private Integer scoreId;

    /**
     * 关联的报名编号
     */
    private String registrationId;

    /**
     * 考试科目（科目一/科目二/科目三/科目四）
     */
    private String subject;

    /**
     * 考试分数
     */
    private BigDecimal score;

    /**
     * 考试次数(数据库中该列已删）
     */
/*    @TableField("attempt_number")
    private Integer attemptNumber;*/

    /**
     * 考试日期
     */
    private LocalDate examDate;

    /**
     * 考试结果（未通过/已通过）
     */
    private String status;

    @TableField(exist = false)
    private String userName;
}
