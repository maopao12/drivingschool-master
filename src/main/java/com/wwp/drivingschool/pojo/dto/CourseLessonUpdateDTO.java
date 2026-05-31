package com.wwp.drivingschool.pojo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import javax.validation.constraints.NotNull;

/**
 * @author ${王遗芃}
 * @date 2025/5/16 16:39
 */
@Data
public class CourseLessonUpdateDTO {

    @Schema(description = "课时ID")
    @NotNull(message = "课时ID不能为空")
    private Long id;

    @Schema(description = "课时标题")
    @NotBlank(message = "课时标题不能为空")
    private String title;

    @Schema(description = "内容类型")
    @NotNull(message = "内容类型不能为空  1:视频, 2:PDF, 3:图文")
    private Integer contentType;

    @Schema(description = "资源地址")
    @NotBlank(message = "资源地址不能为空")
    private String contentUrl;

    @Schema(description = "排序")
    private Integer sort;
}
