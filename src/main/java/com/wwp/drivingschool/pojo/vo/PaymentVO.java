package com.wwp.drivingschool.pojo.vo;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author wwp
 */
@Data
public class PaymentVO {
    @Schema(description = "支付ID")
    private String paymentId;
    @Schema(description = "报名ID")
    private String registrationId;
    @Schema(description = "支付状态")
    private String paymentStatusLabel;
    @Schema(description = "支付方式")
    private String paymentMethodLabel;
    @Schema(description = "支付金额")
    private BigDecimal amountPaid;
    @Schema(description = "支付时间")
    private LocalDateTime paymentDate;
}
