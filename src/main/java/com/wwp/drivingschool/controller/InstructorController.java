package com.wwp.drivingschool.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wwp.drivingschool.common.Result;
import com.wwp.drivingschool.enums.StatusCode;
import com.wwp.drivingschool.mapper.InstructorsMapper;
import com.wwp.drivingschool.pojo.Instructors;
import com.wwp.drivingschool.pojo.dto.InstructorDTO;
import com.wwp.drivingschool.service.InstructorsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * @author wwp
 */
@Tag(name = "教练信息表（教练简历）")
@RestController
@RequiredArgsConstructor
@RequestMapping("/instructors")
public class InstructorController {

    private final InstructorsService instructorService;
    private final InstructorsMapper instructorMapper;

    @Operation(summary = "新增信息")
    @PostMapping("/add")
    public Result addInstructor(@RequestBody InstructorDTO dto) {
        try {
            instructorService.addInstructor(dto);
            return Result.success("新增成功");
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_INSERT_FAILED, e.getMessage());
        }

    }
    @Operation(summary = "更新信息")
    @PostMapping("/update")
    public Result updateInstructor(@RequestBody InstructorDTO dto) {
        try {
            instructorService.updateInstructor(dto);
            return Result.success("更新成功");
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_UPDATE_FAILED, e.getMessage());
        }
    }

    @Operation(summary = "删除信息")
    @DeleteMapping("/delete/{instructorId}")
    public Result deleteInstructor(@PathVariable String instructorId) {
        try {
            if (instructorService.getById(instructorId) == null||instructorMapper.selectById(instructorId)==null) {
                return Result.of(StatusCode.INVALID_USER_INPUT);
            }
            instructorService.deleteInstructor(instructorId);
            return Result.success("删除成功");
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_DELETE_FAILED, e.getMessage());
        }
    }

    @Operation(summary = "查询信息")
    @GetMapping("/{instructorId}")
    public Result getInstructor(@PathVariable String instructorId) {
        try {
            Instructors instructor = instructorService.getById(instructorId);
            if (instructor == null) {
                return Result.of(StatusCode.DATA_QUERY_FAILED);
            }
            return Result.success(instructor);
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_QUERY_FAILED, e.getMessage());
        }
    }

    @Operation(summary = "分页查询教练信息")
    @GetMapping("/page")
    public Result getInstructorsPage(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String phoneNumber,
            @RequestParam( required = false) String licenseType) {

        try {
            Page<Instructors> page = instructorService.getInstructorsPage(pageNum, pageSize, name, phoneNumber,licenseType);
            return Result.success(page);
        } catch (Exception e) {
            return Result.of(StatusCode.DATA_QUERY_FAILED, e.getMessage());
        }
    }
}
