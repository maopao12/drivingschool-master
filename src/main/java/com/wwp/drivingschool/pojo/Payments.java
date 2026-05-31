package com.wwp.drivingschool.pojo;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 学员支付信息表
 * @TableName payments
 */
@TableName(value ="payments")
@Data
public class Payments {
    /**
     * 支付记录唯一标识符 (UUID)
     */
    @TableId
    private String paymentId;

    /**
     * 关联的报名编号
     */
    private String registrationId;

    /**
     * 支付状态
     */
    private Integer paymentStatusCode;

    /**
     * 支付方式
     */
    private Integer paymentMethodCode;

    /**
     * 第三方交易编号
     */
    private String transactionId;

    /**
     * 支付金额
     */
    private BigDecimal amountPaid;

    /**
     * 支付时间
     */
    private LocalDateTime paymentDate;
}