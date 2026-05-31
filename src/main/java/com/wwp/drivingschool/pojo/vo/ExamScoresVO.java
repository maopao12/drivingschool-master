package com.wwp.drivingschool.pojo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class ExamScoresVO {

    @Schema(description = "成绩记录ID")
    private Integer scoreId;
    @Schema(description = "考试报名ID")
    private String registrationId;
    @Schema(description = "考试科目")
    private String subject;
    @Schema(description = "考试成绩")
    private BigDecimal score;
    @Schema(description = "考试尝试次数")
    private Integer attemptNumber;
    @Schema(description = "考试日期")
    private Date examDate;
    @Schema(description = "考试状态")
    private String status;

    // 关联的用户信息
    @Schema(description = "用户姓名")
    private String userName;
    @Schema(description = "用户ID")
    private String userId;


    // 可选的扩展字段
//    private String userPhone;  // 用户手机号
//    private String idCardNumber; // 身份证号
}