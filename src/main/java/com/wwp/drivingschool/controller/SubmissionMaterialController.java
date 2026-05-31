package com.wwp.drivingschool.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wwp.drivingschool.common.Result;
import com.wwp.drivingschool.enums.StatusCode;
import com.wwp.drivingschool.pojo.SubmissionMaterials;
import com.wwp.drivingschool.service.SubmissionMaterialsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * @author wwp
 */
@Tag(name = "学员提交的报名材料表")
@RestController
@RequiredArgsConstructor
@RequestMapping("/submission-materials")
public class SubmissionMaterialController {

    private final SubmissionMaterialsService submissionMaterialService;

    @Operation(summary = "保存材料信息")
    @PostMapping("/save")
    public Result saveMaterial(@RequestBody SubmissionMaterials material) {
        try {
            boolean isSuccess = submissionMaterialService.save(material);
            return isSuccess ? Result.success("保存成功") : Result.error("保存失败");
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_INSERT_FAILED, e.getMessage());
        }
    }

    @Operation(summary = "根据 ID 更新材料信息")
    @PutMapping("/update")
    public Result updateMaterial(@RequestBody SubmissionMaterials material) {
        try {
            boolean isUpdated = submissionMaterialService.updateById(material);
            return isUpdated ? Result.success("更新成功") : Result.error("无需更新");
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_UPDATE_FAILED, e.getMessage());
        }
    }

    @Operation(summary = "提交材料（修改 submission_status 为 1）")
    @PostMapping("/submit")
    public Result submitMaterial(@RequestBody SubmissionMaterials material) {
        try {
            boolean isSuccess = submissionMaterialService.submitMaterial(material);
            return isSuccess ? Result.success("提交成功") : Result.error("提交失败");
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_UPDATE_FAILED, e.getMessage());
        }
    }

    @Operation(summary = "根据 ID 删除材料信息")
    @DeleteMapping("/delete/{materialId}")
    public Result deleteMaterial(@PathVariable String materialId) {
        try {
            boolean isDeleted = submissionMaterialService.removeById(materialId);
            return isDeleted ? Result.success("删除成功") : Result.error("删除失败");
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_DELETE_FAILED, e.getMessage());
        }
    }

    @Operation(summary = "根据 ID 查询材料信息")
    @GetMapping("/{materialId}")
    public Result getMaterialById(@PathVariable String materialId) {
        try {
            SubmissionMaterials material = submissionMaterialService.getById(materialId);
            return material != null ? Result.success(material) : Result.error("未找到材料信息");
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_QUERY_FAILED, e.getMessage());
        }
    }

    @Operation(summary = "查询所有材料信息（分页）")
    @GetMapping("/list")
    public Result listMaterials(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        try {
            Page<SubmissionMaterials> result = submissionMaterialService.page(new Page<>(page, size));
            return Result.success(result);
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_QUERY_FAILED, e.getMessage());
        }
    }
}