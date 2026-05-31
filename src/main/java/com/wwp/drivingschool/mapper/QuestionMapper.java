package com.wwp.drivingschool.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.wwp.drivingschool.pojo.Question;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface QuestionMapper extends BaseMapper<Question> {
    // 随机获取五个试题
    @Select("SELECT * FROM question ORDER BY RAND() LIMIT 5")
    List<Question> selectRandomQuestions();

    @Select("SELECT * FROM question")
    List<Question> selectAll();
}