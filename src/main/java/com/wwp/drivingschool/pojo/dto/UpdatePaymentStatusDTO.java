package com.wwp.drivingschool.pojo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import javax.validation.constraints.NotNull;

/**
 * @author ${王遗芃}
 * @date 2025/5/26 15:20
 */
@Data
@Schema(description = "修改支付状态请求参数")
public class UpdatePaymentStatusDTO {

    @Schema(description = "支付ID", example = "9f17cbaa-4589-4076-ab3b-d92751714ff8")
    @NotNull(message = "支付ID不能为空")
    private String paymentId;

    @Schema(description = "新的支付状态码", example = "1")
    @NotNull(message = "支付状态码不能为空")
    private Integer paymentStatusCode;
}
