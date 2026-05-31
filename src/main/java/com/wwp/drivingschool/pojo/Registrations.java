package com.wwp.drivingschool.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * 学员报名信息表
 * @author wwp
 * @TableName registrations
 */
@TableName(value ="registrations")
@Data
public class Registrations {
    /**
     * 报名编号 (UUID)
     */
    @TableId
    private String registrationId;

    /**
     * 关联的用户ID
     */
    private String userId;

    /**
     * 报名类型（驾照类型:C1,C2）
     */
    private String registrationType;

    /**
     * ('上午', '下午', '晚上')
     */
    private String preferredTime;

    /**
     * 备注信息
     */
    private String notes;

    /**
     * 报名日期
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime registrationDate;

    /**
     * 报名状态（0--未提交 1-待审核，2--通过，3--退回）
     */
    private Integer status;

    /**
     * 退回原因
     */
    private String reasonForReturn;
}