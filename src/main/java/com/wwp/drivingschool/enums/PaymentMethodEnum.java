package com.wwp.drivingschool.enums;

import lombok.Getter;

/**
 * 支付方式枚举
 */
@Getter
public enum PaymentMethodEnum {

    /**
     * 微信
     */
    WECHAT(1, "微信"),

    /**
     * 支付宝
     */
    ALIPAY(2, "支付宝"),

    /**
     * 银行卡
     */
    BANK_CARD(3, "银行卡");

    private final int code;
    private final String msg;

    PaymentMethodEnum(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public static String getLabelByCode(Integer paymentMethodCode) {
        for (PaymentMethodEnum e : values()) {
            if (e.getCode() == paymentMethodCode) {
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

    public static PaymentMethodEnum fromCode(int code) {
        for (PaymentMethodEnum e : values()) {
            if (e.getCode() == code) {
                return e;
            }
        }
        throw new IllegalArgumentException("付款方式代码无效: " + code);
    }

    public static PaymentMethodEnum fromMsg(String msg) {
        for (PaymentMethodEnum e : values()) {
            if (e.getMsg().equals(msg)) {
                return e;
            }
        }
        throw new IllegalArgumentException("无效的付款方式消息: " + msg);
    }
}