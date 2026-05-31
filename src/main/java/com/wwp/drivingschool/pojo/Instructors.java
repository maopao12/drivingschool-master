package com.wwp.drivingschool.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 教练信息表（教练简历）
 * @TableName instructors
 */
@TableName(value ="instructors")
@Data
public class Instructors {
    /**
     * 教练唯一标识符 (UUID)
     */
    @TableId
    private String instructorId;

    /**
     * 姓名
     */
    private String name;

    /**
     * 性别
     */
    private Object gender;

    /**
     * 手机号码
     */
    private String phoneNumber;

    /**
     * 邮箱地址
     */
    private String email;

    /**
     * 教学风格描述
     */
    private String teachingStyle;

    /**
     * 可用时间
     */
    private String availableTimes;

    /**
     * 创建时间
     */
    private LocalDateTime createdAt;

    /**
     * 更新时间
     */
    private LocalDateTime updatedAt;

    /**
     * 头像url
     */
    private String avatarUrl;

    /**
     * 教龄
     */
    private Integer seniority;

    /**
     * 驾照信息
     */
    private String licenseType;
}