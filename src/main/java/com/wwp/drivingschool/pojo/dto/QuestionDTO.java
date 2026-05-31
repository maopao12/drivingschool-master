package com.wwp.drivingschool.pojo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class QuestionDTO {
    @Schema(description = "试题ID")
    private Integer questionId;
    @Schema(description = "题目")
    private String content;
    @Schema(description = "选项A")
    private String optionA;
    @Schema(description = "选项B")
    private String optionB;
    @Schema(description = "选项C")
    private String optionC;
    @Schema(description = "选项D")
    private String optionD;
    @Schema(description = "答案")
    private String answer;
    @Schema(description = "解析")
    private String analysis;
}