package com.wwp.drivingschool.pojo.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AssignmentVO {
    private Integer assignmentId;
    private String studentName;
    private String registrationType;
    private LocalDateTime assignedAt;
    private String preferredTime;
    private String phoneNumber;
    private String notes;
    private Integer status;
}