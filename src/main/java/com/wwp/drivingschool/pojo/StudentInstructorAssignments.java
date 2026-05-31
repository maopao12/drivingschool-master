package com.wwp.drivingschool.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 学员与教练分配表
 * @TableName student_instructor_assignments
 */
@TableName(value ="student_instructor_assignments")
@Data
public class StudentInstructorAssignments {
    /**
     * 分配记录ID
     */
    @TableId(type = IdType.AUTO)
    private Integer assignmentId;

    /**
     * 关联的报名编号
     */
    private String registrationId;

    /**
     * 分配的教练ID
     */
    private String instructorId;

    /**
     * 分配时间
     */
    private LocalDateTime assignedAt;

    /**
     * 分配状态1--'待确认', 2--'已确认',3-- '已完成')
     */
    private Integer status;
}