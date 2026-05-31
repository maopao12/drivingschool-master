package com.wwp.drivingschool.pojo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;


import javax.validation.constraints.NotNull;

/**
 * @author ${王遗芃}
 * @date 2025/5/16 16:37
 */
@Data
public class CourseLessonDTO {
    @Schema(description = "章节ID")
    @NotNull(message = "章节ID不能为空")
    private Long chapterId;

    @Schema(description = "课时标题")
    @NotBlank(message = "课时标题不能为空")
    private String title;

    @Schema(description = "内容类型")
    @NotNull(message = "内容类型不能为空  1:视频, 2:PDF, 3:图文")
    private Integer contentType;

    @Schema(description = "资源地址")
    @NotBlank(message = "资源地址不能为空")
    private String contentUrl;
}
