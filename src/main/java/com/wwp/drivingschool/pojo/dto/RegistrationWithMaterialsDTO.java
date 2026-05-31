package com.wwp.drivingschool.pojo.dto;

import com.wwp.drivingschool.pojo.Registrations;
import com.wwp.drivingschool.pojo.SubmissionMaterials;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author wwp
 */
@Data
public class RegistrationWithMaterialsDTO {
    @Schema(description = "报名信息类")
    private Registrations registration = new Registrations();
    @Schema(description = "报名材料类")
    private SubmissionMaterials materials = new SubmissionMaterials();
}