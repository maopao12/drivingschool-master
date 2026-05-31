package com.wwp.drivingschool.controller;

import com.wwp.drivingschool.common.Result;
import com.wwp.drivingschool.service.RegistrationsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * @author wwp
 */
@Tag(name = "审核")
@RestController
@RequiredArgsConstructor
@RequestMapping("/audit")
public class AuditController {

    private final RegistrationsService registrationsService;

    @Operation(summary = "管理员根据 ID审核信息/材料，状态（0--未提交 1-待审核，2--通过，3--退回）")
    @PostMapping("/admin/materials/{registrationId}")
    public Result adminMaterials(
            @PathVariable String registrationId,
            @RequestParam Integer status,
            @RequestParam String reasonForReturn) {
        try {
            boolean success = registrationsService.updateRegistrationAndMaterials(registrationId, status,reasonForReturn);
            if (success) {
                return Result.success("审核状态更新成功");
            } else {
                return Result.error("审核状态更新失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("系统异常：" + e.getMessage());
        }
    }


}
