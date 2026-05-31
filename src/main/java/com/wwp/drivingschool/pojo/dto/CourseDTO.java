package com.wwp.drivingschool.pojo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * @author ${王遗芃}
 * @date 2025/5/16 15:14
 */
@Data
public class CourseDTO {
    @Schema(description = "课程名称（必填）")
    @NotBlank(message = "课程名称不能为空")
    private String name;

    @Schema(description = "课程描述（可选）")
    private String description;

    @Schema(description = "课程封面图地址（可选）")
    private String coverUrl;
}
