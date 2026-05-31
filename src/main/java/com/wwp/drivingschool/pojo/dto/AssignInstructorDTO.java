package com.wwp.drivingschool.pojo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author ${王遗芃}
 * @date 2025/5/15 14:23
 */
@Data
public class AssignInstructorDTO {
    @Schema(description="用户ID")
    private String userId;
    @Schema(description="教练ID")
    private String instructorId;
}
