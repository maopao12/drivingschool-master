package com.wwp.drivingschool.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wwp.drivingschool.common.Result;
import com.wwp.drivingschool.enums.StatusCode;
import com.wwp.drivingschool.pojo.Registrations;
import com.wwp.drivingschool.pojo.dto.RegistrationMaterialQueryDTO;
import com.wwp.drivingschool.pojo.dto.RegistrationWithMaterialsDTO;
import com.wwp.drivingschool.service.RegistrationsService;
import com.wwp.drivingschool.service.SubmissionMaterialsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.baomidou.mybatisplus.core.metadata.IPage;

import java.util.Map;

/**
 * @author wwp
 */
@Tag(name = "报名信息表")
@RestController
@RequiredArgsConstructor
@RequestMapping("/registrations")
public class RegistrationController {

    private final RegistrationsService registrationService;
    private final SubmissionMaterialsService submissionMaterialService;

    /**
     * 单一保存，根据需要调用
     * @param registration
     * @return
     */
    @Operation(summary = "保存报名信息")
    @PostMapping("/save")
    public Result saveRegistration(@RequestBody Registrations registration) {
        try {
            if (registration.getRegistrationId() == null || registration.getRegistrationId().isEmpty()) {
                return Result.success(registrationService.save(registration));
            } else {
                boolean isUpdated = registrationService.updateById(registration);
                return Result.success(isUpdated ? "更新成功" : "无需更新");
            }
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_INSERT_FAILED, e.getMessage());
        }
    }

    /**
     * 个人感觉接口废弃
     * @param registrationId
     * @return
     */
    @Operation(summary = "根据 ID 更新，并修改 status 为 1")
    @PostMapping("/submit/{registrationId}")
    public Result submitRegistration(@PathVariable String registrationId) {
        try {
            boolean isSuccess = registrationService.submitRegistration(registrationId);
            return isSuccess ? Result.success("提交成功") : Result.error("提交失败");
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_UPDATE_FAILED, e.getMessage());
        }
    }

    /**
     * 级联删除报名信息和材料
     * @param registrationId
     * @return
     */
    @Operation(summary = "根据 ID 删除报名信息")
    @DeleteMapping("/delete/{registrationId}")
    public Result deleteRegistration(@PathVariable String registrationId) {
        try {
            boolean isDeleted = registrationService.removeById(registrationId);
            return isDeleted ? Result.success("删除成功") : Result.error("删除失败");
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_DELETE_FAILED, e.getMessage());
        }
    }

    @Operation(summary = "根据 ID 查询报名信息")
    @GetMapping("/{registrationId}")
    public Result getRegistrationById(@PathVariable String registrationId) {
        try {
            Registrations registration = registrationService.getById(registrationId);
            return registration != null ? Result.success(registration) : Result.error("未找到报名信息");
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_QUERY_FAILED, e.getMessage());
        }
    }

    @Operation(summary = "根据 UserID 查询报名信息")
    @GetMapping("/getregistrationsUserid/{UserId}")
    public Result getRegistrationByUserId(@PathVariable String UserId) {
        try {
            Registrations registration = registrationService.getByUserId(UserId);
            return registration != null ? Result.success(registration) : Result.error("未找到报名信息");
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_QUERY_FAILED, e.getMessage());
        }
    }

    @Operation(summary = "根据 UserID 查询报名信息及材料")
    @GetMapping("/getAll/{UserId}")
    public Result getRegistrationAll(@PathVariable String UserId) {
        try {
            RegistrationWithMaterialsDTO registration = registrationService.getByAll(UserId);
            return registration != null ? Result.success(registration) : Result.error("未找到报名信息");
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_QUERY_FAILED, e.getMessage());
        }
    }


    @Operation(summary = "查询所有报名信息（分页）")
    @GetMapping("/list")
    public Result listRegistrations(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        try {
            Page<Registrations> result = registrationService.page(new Page<>(page, size));
            return Result.success(result);
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_QUERY_FAILED, e.getMessage());
        }
    }

    /**
     * 保存报名信息和材料
     * status不传或者传值为0时，保存
     * status为1时，提交
     * @param dto
     * @return
     */
    @Operation(summary = "保存/提交报名信息及材料")
    @PostMapping("/save-information-materials")
    public Result saveRegistration(@RequestBody RegistrationWithMaterialsDTO dto) {
        try {
            return registrationService.saveRegistrationAndMaterials(dto);
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_UPDATE_FAILED, e.getMessage());
        }
    }

    /**
     * 看业务需求具体是要所有的
     * 还是单一查询后使用控件根据id查详情
     * @param current
     * @param size
     * @param query
     * @return
     */
    @Operation(summary = "查询所有报名信息及材料（分页）")
    @PostMapping("/search")
    public Result searchRegistrationsWithMaterials(
            @RequestParam(defaultValue = "1") int current,
            @RequestParam(defaultValue = "10") int size,
            @RequestBody RegistrationMaterialQueryDTO query) {
        try {
            Page<Map<String, Object>> page = new Page<>(current, size);
            IPage<Map<String, Object>> result = registrationService.getRegistrationsWithMaterialsByCondition(page, query);
            return Result.success(result);
        } catch (Exception e) {
            return Result.error("查询失败：" + e.getMessage());
        }
    }


}