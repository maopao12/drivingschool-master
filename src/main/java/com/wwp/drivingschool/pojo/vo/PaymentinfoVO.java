package com.wwp.drivingschool.pojo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 支付记录 + 用户信息 + 报名信息 的展示对象
 */
@Data
@Schema(description = "支付记录详情（包含用户与报名信息）")
public class PaymentinfoVO {

    @Schema(description = "支付ID", example = "PAY-20250525-001")
    private String paymentId;

    @Schema(description = "报名ID", example = "REG-20250525-001")
    private String registrationId;

    @Schema(description = "支付状态码", example = "1")
    private Integer paymentStatusCode;

    @Schema(description = "支付方式代码", example = "2")
    private Integer paymentMethodCode;

    @Schema(description = "支付状态标签", example = "已支付")
    private String paymentStatusLabel;

    @Schema(description = "支付方式标签", example = "支付宝")
    private String paymentMethodLabel;

    @Schema(description = "第三方交易编号", example = "TRADE_20250525123456")
    private String transactionId;

    @Schema(description = "支付金额", example = "3980.00")
    private BigDecimal amountPaid;

    @Schema(description = "支付时间", example = "2025-05-25T10:30:00")
    private LocalDateTime paymentDate;

    // ================== 用户信息 ==================

    @Schema(description = "用户ID", example = "USER-20250525-001")
    private String userId;

    @Schema(description = "用户名", example = "zhangsan")
    private String username;

    @Schema(description = "真实姓名", example = "张三")
    private String name;

    @Schema(description = "手机号", example = "13800138000")
    private String phoneNumber;

    // ================== 报名信息 ==================

    @Schema(description = "报名类型", example = "C1")
    private String registrationType;

    @Schema(description = "期望时间段", example = "上午")
    private String preferredTime;

    @Schema(description = "报名状态码", example = "2")
    private Integer status;

    @Schema(description = "报名状态标签", example = "通过")
    private String statusLabel;
}
