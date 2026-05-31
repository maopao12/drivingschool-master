package com.wwp.drivingschool.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wwp.drivingschool.enums.PaymentStatusEnum;
import com.wwp.drivingschool.mapper.PaymentsMapper;
import com.wwp.drivingschool.pojo.Payments;
import com.wwp.drivingschool.pojo.dto.CreatePaymentDTO;
import com.wwp.drivingschool.pojo.vo.PaymentVO;
import com.wwp.drivingschool.pojo.vo.PaymentinfoVO;
import com.wwp.drivingschool.service.PaymentsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.wwp.drivingschool.enums.PaymentMethodEnum;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
* @author admin
* @description 针对表【payments(学员支付信息表)】的数据库操作Service实现
* @createDate 2025-05-22 15:09:52
*/
@Service
@RequiredArgsConstructor
public class PaymentsServiceImpl extends ServiceImpl<PaymentsMapper, Payments>
    implements PaymentsService{

    private final PaymentsMapper paymentMapper;

    @Override
    public void createPayment(String registrationId, CreatePaymentDTO dto) {
        String paymentId = UUID.randomUUID().toString();
        Payments payment = new Payments();
        payment.setPaymentId(paymentId);
        payment.setRegistrationId(registrationId);
        //金额存在就算已支付
        if (dto.getAmountPaid() != null && dto.getAmountPaid().compareTo(BigDecimal.ZERO) > 0) {
            payment.setPaymentStatusCode(PaymentStatusEnum.PAID.getCode());
        }else {
            payment.setPaymentStatusCode(PaymentStatusEnum.UNPAID.getCode());
        }
        if (dto.getPaymentMethodCode() != null) {
            payment.setPaymentMethodCode(dto.getPaymentMethodCode());
        }
        payment.setTransactionId(UUID.randomUUID().toString());
        payment.setAmountPaid(dto.getAmountPaid());
        // 设置支付时间，若为空则使用当前时间
        //payment.setPaymentDate(dto.getPaymentDate() != null ? dto.getPaymentDate() : LocalDateTime.now());
        paymentMapper.insert(payment);
    }

    @Override
    public List<PaymentVO> getPaymentsByUserId(String userId) {
        List<Payments> payments = paymentMapper.selectPaymentsByUserId(userId);

        return payments.stream().map(payment -> {
            PaymentVO vo = new PaymentVO();
            vo.setPaymentId(payment.getPaymentId());
            vo.setRegistrationId(payment.getRegistrationId());
            vo.setAmountPaid(payment.getAmountPaid());
            vo.setPaymentDate(payment.getPaymentDate());
            vo.setPaymentMethodLabel(PaymentMethodEnum.getLabelByCode(payment.getPaymentMethodCode()));
            vo.setPaymentStatusLabel(PaymentStatusEnum.getLabelByCode(payment.getPaymentStatusCode()));


            return vo;
        }).collect(Collectors.toList());
    }

    @Override
    public Page<PaymentinfoVO> getAllPayments(Integer pageNum,
                                              Integer pageSize,
                                              String username,
                                              String phoneNumber,
                                              String registrationType,
                                              Integer paymentStatus,
                                              BigDecimal amountMin,
                                              BigDecimal amountMax) {
        Page<PaymentinfoVO> page = new Page<>(pageNum, pageSize);
        Page<PaymentinfoVO> paymentinfoVOPage = paymentMapper.selectAllPaymentsWithUserInfo(page, username, phoneNumber, registrationType, paymentStatus, amountMin, amountMax);
        for (PaymentinfoVO vo : paymentinfoVOPage.getRecords()) {
            vo.setPaymentMethodLabel(PaymentMethodEnum.getLabelByCode(vo.getPaymentMethodCode()));
            vo.setPaymentStatusLabel(PaymentStatusEnum.getLabelByCode(vo.getPaymentStatusCode()));
        }
        return paymentinfoVOPage;
    }

    @Override
    public boolean updatePaymentStatus(String paymentId, Integer paymentStatusCode) {
        // 1. 根据 code 获取对应的状态标签（msg）
        String statusLabel = PaymentStatusEnum.getLabelByCode(paymentStatusCode);
        if (statusLabel == null) {
            throw new IllegalArgumentException("无效的支付状态码: " + paymentStatusCode);
        }
        // 2. 查询当前状态（避免重复更新）
        String currentStatus = paymentMapper.getPaymentStatusById(paymentId);
        if (currentStatus == null) {
            throw new IllegalArgumentException("找不到对应的支付记录: " + paymentId);
        }
        if (currentStatus.equals(statusLabel)) {
            return true;
        }
        // 3. 执行更新
        int rows = paymentMapper.updatePaymentStatus(paymentId, paymentStatusCode);
        return rows > 0;
    }
}




