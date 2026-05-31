package com.wwp.drivingschool.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 试题库
 * @TableName question
 */
@TableName(value = "question")
@Data
public class Question {
    /**
     * 编号
     */
    @TableId(type = IdType.AUTO)
    private Integer questionId;

    /**
     * 题目
     */
    private String content;

    /**
     * 选项A
     */
    @TableField("option_A")
    private String optionA;

    /**
     * 选项B
     */
    @TableField("option_B")
    private String optionB;

    /**
     * 选项C
     */
    @TableField("option_C")
    private String optionC;

    /**
     * 选项D
     */
    @TableField("option_D")
    private String optionD;

    /**
     * 答案
     */
    private String answer;

    /**
     * 解析
     */
    private String analysis;
}