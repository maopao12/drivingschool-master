package com.wwp.drivingschool.pojo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import javax.validation.constraints.NotNull;

/**
 * @author ${王遗芃}
 * @date 2025/5/16 16:12
 */
@Data
public class CourseChapterUpdateDTO {
    @Schema(description = "章节ID")
    @NotNull(message = "章节ID不能为空")
    private Long id;

    @Schema(description = "章节标题")
    private String title;

    @Schema(description = "章节排序")
    private Integer sort;
}
