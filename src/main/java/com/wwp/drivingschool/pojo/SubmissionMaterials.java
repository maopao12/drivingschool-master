package com.wwp.drivingschool.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 学员提交的报名材料表
 * @TableName submission_materials
 */
@TableName(value ="submission_materials")
@Data
public class SubmissionMaterials {
    /**
     * 材料ID
     */
    @TableId
    private String materialId;

    /**
     * 关联的报名编号
     */
    private String registrationId;

    /**
     * 身份证正面图片路径
     */
    private String idCardFront;

    /**
     * 身份证背面图片路径
     */
    private String idCardBack;

    /**
     * 体检表图片存放路径
     */
    private String idPhysicalUrl;

    /**
     * 个人照片路径
     */
    private String photo;

    /**
     * 材料提交状态（0--未提交 1-待审核，2--通过，3--退回）
     */
    private Integer submissionStatus;

    /**
     * 提交时间
     */
    private LocalDateTime submittedAt;

    /**
     * 审核完成时间
     */
    private LocalDateTime reviewedAt;

    /**
     * 审核人ID（管理员）
     */
    private String reviewerId;
}