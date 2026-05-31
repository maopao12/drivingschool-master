package com.wwp.drivingschool.pojo.dto;

import com.wwp.drivingschool.pojo.Instructors;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author wwp
 */
@Data
public class InstructorDTO extends Instructors {
    @Schema(description = "教练ID")
    @NotBlank(message = "教练ID不能为空")
    private String instructorId;
    @Schema(description = "姓名")
    private String name;
    @Schema(description = "性别")
    private String gender;
    @Schema(description = "手机号")
    private String phoneNumber;
    @Schema(description = "邮箱")
    private String email;
    @Schema(description = "教学方式")
    private String teachingStyle;
    @Schema(description = "可用时间")
    private String availableTimes;
    @Schema(description = "创建时间")
    private LocalDateTime createdAt;
    @Schema(description = "更新时间")
    private LocalDateTime updatedAt;
    @Schema(description = "头像url")
    private String avatarUrl;
    @Schema(description = "教龄")
    private Integer seniority;
    @Schema (description = "驾照类型")
     private String licenseType;
}
