package com.wwp.drivingschool.pojo.vo;

import com.wwp.drivingschool.pojo.LearningProgress;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;

/**
 * 学习进度视图对象
 */
@Data
public class LearningProgressVO {

    @Schema(description = "进度ID")
    private Integer progressId;

    @Schema(description = "报名编号")
    private String registrationId;

    @Schema(description = "课程名称")
    private String courseName;

    @Schema(description = "已完成学时")
    private Integer completedHours;

    @Schema(description = "总学时")
    private Integer totalHours;

    @Schema(description = "最后更新时间")
    private Date lastUpdated;

    // 关联用户信息
    @Schema(description = "用户ID")
    private String userId;

    @Schema(description = "用户姓名")
    private String userName;
}