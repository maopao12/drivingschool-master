package com.wwp.drivingschool.pojo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author ${王遗芃}
 * @date 2025/5/16 15:56
 */
@Data
public class CourseChapterDTO {
    @Schema(description = "课程ID")
    private Long courseId;

    @Schema(description = "章节标题")
    private String title;
}
