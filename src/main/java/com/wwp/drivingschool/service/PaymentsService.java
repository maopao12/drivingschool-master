package com.wwp.drivingschool.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wwp.drivingschool.pojo.Payments;
import com.baomidou.mybatisplus.extension.service.IService;
import com.wwp.drivingschool.pojo.dto.CreatePaymentDTO;
import com.wwp.drivingschool.pojo.vo.PaymentVO;
import com.wwp.drivingschool.pojo.vo.PaymentinfoVO;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.List;

/**
* @author admin
* @description 针对表【payments(学员支付信息表)】的数据库操作Service
* @createDate 2025-05-22 15:09:52
*/
public interface PaymentsService extends IService<Payments> {

    void createPayment(String registrationId, CreatePaymentDTO dto) throws ParseException;

    List<PaymentVO> getPaymentsByUserId(String userId);

    Page<PaymentinfoVO> getAllPayments(Integer pageNum, Integer pageSize, String username, String phoneNumber, String registrationType, Integer paymentStatus, BigDecimal amountMin, BigDecimal amountMax);

    boolean updatePaymentStatus(String paymentId, Integer paymentStatusCode);
}
