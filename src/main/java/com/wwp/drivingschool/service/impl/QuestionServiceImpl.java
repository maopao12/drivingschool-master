package com.wwp.drivingschool.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.wwp.drivingschool.common.Result;
import com.wwp.drivingschool.mapper.QuestionMapper;
import com.wwp.drivingschool.pojo.Question;
import com.wwp.drivingschool.service.QuestionService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class QuestionServiceImpl extends ServiceImpl<QuestionMapper, Question> implements QuestionService {

    private final QuestionMapper questionMapper;

    @Override
    public Result saveQuestion(Question questionDTO) {
        boolean saved = save(questionDTO);
        if (saved) {
            return Result.success(questionDTO);
        } else {
            return Result.error("添加试题失败");
        }
    }

    @Override
    public Result deleteQuestionById(Integer questionId) {
        boolean deleted = removeById(questionId);
        if (deleted) {
            return Result.success("删除成功");
        } else {
            return Result.error("删除失败");
        }
    }

    @Override
    public Result updateQuestion(Question questionDTO) {
        boolean updated = updateById(questionDTO);
        if (updated) {
            return Result.success(questionDTO);
        } else {
            return Result.error("更新失败");
        }
    }

    @Override
    public Result getQuestionById(Integer questionId) {
        Question questionDTO = getById(questionId);
        if (questionDTO != null) {
            return Result.success(questionDTO);
        } else {
            return Result.error("未找到试题");
        }
    }

    @Override
    public Result getRandomQuestions() {
        List<Question> questionDTOs = getBaseMapper().selectRandomQuestions();
        if (questionDTOs != null && !questionDTOs.isEmpty()) {
            return Result.success(questionDTOs);
        } else {
            return Result.error("未找到试题");
        }
    }

    @Override
    public List<Question> getAllQuestions() {
        return questionMapper.selectAll();
    }

    @Override
    public List<Question> getFirstNQuestions(int i) {
        return questionMapper.selectList(new QueryWrapper<Question>().last("LIMIT " + i));
    }
}