package com.wwp.drivingschool.service;

import com.wwp.drivingschool.common.Result;
import com.wwp.drivingschool.pojo.Question;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface QuestionService extends IService<Question> {
    // 增
    Result saveQuestion(Question questionDTO);

    // 删
    Result deleteQuestionById(Integer questionId);

    // 改
    Result updateQuestion(Question questionDTO);

    // 查单个
    Result getQuestionById(Integer questionId);

    // 随机查五个
    Result getRandomQuestions();

    List<Question> getAllQuestions();

    List<Question> getFirstNQuestions(int i);
}