package com.wwp.drivingschool.pojo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author ${王遗芃}
 * @date 2025/4/22 12:16
 */
@Data
public class RegistrationMaterialQueryDTO {

    @Schema(description = "备注信息")
    private String notes;

    @Schema(description = "偏好时间")
    private String preferredTime;

    @Schema(description = "报名类型（C1, C2）")
    private String registrationType;

    @Schema(description = "报名状态")
    private Long status;

    @Schema(description = "材料提交状态")
    private Long submissionStatus;

    @Schema(description = "用户ID")
    private String userId;
}
