package com.wwp.drivingschool.pojo.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * @author ${王遗芃}
 * @date 2025/5/29 15:51
 */

@Data
@Schema(description = "学员考试信息VO")
public class StudentExamVO {

    @Schema(description = "用户ID", example = "user123456")
    private String userId;

    @Schema(description = "用户名", example = "zhangsan123")
    private String username;

    @Schema(description = "学员姓名", example = "张三")
    private String studentName;

    @Schema(description = "性别", example = "男 / 女")
    private String gender;

    @Schema(description = "手机号", example = "13800000000")
    private String phoneNumber;

    @Schema(description = "身份证号", example = "110101199001010000")
    private String idCardNumber;

    @Schema(description = "科目", example = "科目一")
    private String subject;

    @Schema(description = "成绩", example = "90.50")
    private BigDecimal score;

    @Schema(description = "考试状态", example = "已通过 / 未通过")
    private String status;

    @Schema(description = "考试日期", example = "2025-04-01")
    private LocalDate examDate;

    @Schema(description = "报名编号", example = "reg123456")
    private String registrationId;
}