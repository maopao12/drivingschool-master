package com.wwp.drivingschool.pojo.dto;

import lombok.Data;

/**
 * @author ${王遗芃}
 * @date 2025/5/29 15:58
 */
@Data
public class StudentExamQueryDTO {
    private int page = 1;
    private int size = 10;
    private String keyword;
    private String instructorId;
}
