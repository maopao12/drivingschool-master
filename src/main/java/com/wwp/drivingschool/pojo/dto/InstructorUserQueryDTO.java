package com.wwp.drivingschool.pojo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 根据instructor_id查询用户信息（教练端）请求参
 */
@Data
public class InstructorUserQueryDTO {
    /**
     * 教练ID
     */
    private String instructorId;
    @Schema(description = "当前页码")
    private Integer page;
    @Schema(description = "每页数量")
    private Integer size;
    @Schema(description = "模糊查询关键词：姓名、手机号、身份证号")
    private String keyword;
}
