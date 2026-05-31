package com.wwp.drivingschool.enums;

import lombok.Getter;

@Getter
public enum PaymentStatusEnum {

    /**
     * 未支付
     */
    UNPAID(0, "未支付"),

    /**
     * 已支付
     */
    PAID(1, "已支付"),

    /**
     * 退款中
     */
    REFUNDING(2, "退款中"),

    /**
     * 已退款
     */
    REFUNDED(3, "已退款");

    private final int code;
    private final String msg;

    PaymentStatusEnum(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public static String getLabelByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (PaymentStatusEnum e : values()) {
            if (e.getCode() == code) {
                return e.getMsg();
            }
        }
        return null;
    }

    public int getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }

    public static PaymentStatusEnum fromCode(int code) {
        for (PaymentStatusEnum e : values()) {
            if (e.getCode() == code) {
                return e;
            }
        }
        throw new IllegalArgumentException("付款状态代码无效: " + code);
    }

    public static PaymentStatusEnum fromMsg(String msg) {
        for (PaymentStatusEnum e : values()) {
            if (e.getMsg().equals(msg)) {
                return e;
            }
        }
        throw new IllegalArgumentException("无效的付款状态消息: " + msg);
    }
}
