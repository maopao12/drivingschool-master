package com.wwp.drivingschool.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wwp.drivingschool.common.Result;
import com.wwp.drivingschool.enums.PaymentMethodEnum;
import com.wwp.drivingschool.enums.PaymentStatusEnum;
import com.wwp.drivingschool.enums.StatusCode;
import com.wwp.drivingschool.pojo.dto.CreatePaymentDTO;
import com.wwp.drivingschool.pojo.dto.UpdatePaymentStatusDTO;
import com.wwp.drivingschool.pojo.vo.PaymentVO;
import com.wwp.drivingschool.pojo.vo.PaymentinfoVO;
import com.wwp.drivingschool.service.PaymentsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Tag( name = "支付信息" )
@RestController
@RequiredArgsConstructor
@RequestMapping("/payments")
public class PaymentsController {

    private final PaymentsService paymentService;

    @Operation(summary = "根据报名ID创建支付记录，若有金额则状态为已支付")
    @PostMapping("/payment/create")
    public Result createPayment(@RequestParam("registrationId") String registrationId,
                                @RequestBody CreatePaymentDTO dto) {
        try {
            paymentService.createPayment(registrationId, dto);
            return Result.success("支付记录创建成功");
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_INSERT_FAILED, e.getMessage());
        }
    }

    @Operation(summary = "根据用户ID查询所有支付记录")
    @GetMapping("/user/{userId}")
    public Result getPaymentsByUserId(@PathVariable String userId) {
        try {
            List<PaymentVO> payments = paymentService.getPaymentsByUserId(userId);
            return Result.success( payments);
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_QUERY_FAILED, "支付记录查询失败：" + e.getMessage());
        }
    }

    @Operation(summary = "查询所有用户的支付记录（支持分页和模糊查询）")
    @GetMapping
    public Result getAllPayments(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String phoneNumber,
            @RequestParam(required = false) String registrationType,
            @RequestParam(required = false) Integer paymentStatus,
            @RequestParam(required = false) BigDecimal amountMin,
            @RequestParam(required = false) BigDecimal amountMax) {
        try {
            Page<PaymentinfoVO> result = paymentService.getAllPayments(pageNum, pageSize,
                    username, phoneNumber, registrationType, paymentStatus, amountMin, amountMax);
            return Result.success(result);
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_QUERY_FAILED, "支付记录查询失败：" + e.getMessage());
        }
    }

    @PostMapping("/status")
    @Operation(summary = "根据支付ID更新支付状态")
    public Result updatePaymentStatus(@RequestBody UpdatePaymentStatusDTO dto) {
        try {
            boolean success = paymentService.updatePaymentStatus(dto.getPaymentId(), dto.getPaymentStatusCode());
            if (!success) {
                return Result.of(StatusCode.DATA_UPDATE_FAILED, "支付状态更新失败");
            }
            return Result.success("支付状态更新成功");
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_UPDATE_FAILED, "支付状态更新失败：" + e.getMessage());
        }
    }

    @Operation(summary = "获取所有支付方式")
    @GetMapping("/payment/methods")
    public Result getPaymentMethods() {
        try {
            List<Map<String, Object>> methods = new ArrayList<>();
            for (PaymentMethodEnum method : PaymentMethodEnum.values()) {
                Map<String, Object> item = new HashMap<>();
                item.put("code", method.getCode());
                item.put("msg", method.getMsg());
                methods.add(item);
            }
            return Result.success(methods);
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_QUERY_FAILED, "获取支付方式失败：" + e.getMessage());
        }
    }

    @Operation(summary = "获取所有支付状态")
    @GetMapping("/payment/statuses")
    public Result getPaymentStatuses() {
        try {
            List<Map<String, Object>> statuses = new ArrayList<>();
            for (PaymentStatusEnum status : PaymentStatusEnum.values()) {
                Map<String, Object> item = new HashMap<>();
                item.put("code", status.getCode());
                item.put("msg", status.getMsg());
                statuses.add(item);
            }
            return Result.success(statuses);
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_QUERY_FAILED, "获取支付状态失败：" + e.getMessage());
        }
    }
}
