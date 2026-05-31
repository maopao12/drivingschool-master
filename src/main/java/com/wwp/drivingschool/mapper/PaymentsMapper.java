package com.wwp.drivingschool.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wwp.drivingschool.pojo.Payments;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.wwp.drivingschool.pojo.vo.PaymentinfoVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;

/**
* @author admin
* @description 针对表【payments(学员支付信息表)】的数据库操作Mapper
* @createDate 2025-05-22 15:09:52
* @Entity com.wwp.drivingschool.pojo.Payments
*/
@Mapper
public interface PaymentsMapper extends BaseMapper<Payments> {

    List<Payments> selectPaymentsByUserId(String userId);

    Page<PaymentinfoVO> selectAllPaymentsWithUserInfo(
            @Param("page") Page<PaymentinfoVO> page,
            @Param("username") String username,
            @Param("phoneNumber") String phoneNumber,
            @Param("registrationType") String registrationType,
            @Param("paymentStatus") Integer paymentStatus,
            @Param("amountMin") BigDecimal amountMin,
            @Param("amountMax") BigDecimal amountMax);

    String getPaymentStatusById(@Param("paymentId") String paymentId);

    int updatePaymentStatus(@Param("paymentId") String paymentId,
                            @Param("newStatus") Integer newStatus);
}




