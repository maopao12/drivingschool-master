package com.wwp.drivingschool.pojo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author ${王遗芃}
 * @date 2025/5/15 14:33
 */
@Data
public class UpdateAssignmentStatusDTO {
    @Schema(description = "分配记录ID")
    private Integer assignmentId;
    @Schema(description = "状态 0-'拒绝', 1--'待确认', 2--'已确认',3--'已完成'")
    private Integer status;
}
