package com.wwp.drivingschool.pojo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CreatePaymentDTO {
    @Schema(description = "支付方式 code")
    private Integer paymentMethodCode;
    @Schema(description = "支付金额")
    private BigDecimal amountPaid;
}
