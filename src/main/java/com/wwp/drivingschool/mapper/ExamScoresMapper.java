package com.wwp.drivingschool.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wwp.drivingschool.pojo.ExamScores;
import com.wwp.drivingschool.pojo.vo.ExamScoresVO;
import com.wwp.drivingschool.pojo.vo.StudentExamVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;
import java.util.List;


@Mapper
public interface ExamScoresMapper extends BaseMapper<ExamScores> {

    IPage<ExamScoresVO> selectScores(Page<ExamScores> page, @Param("name") String name, @Param("subject") String subject, @Param("status") String status, @Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);

    List<ExamScores> selectExamScoresByRegistrationIdAndSubject(@Param("registrationId") String registrationId, @Param("subject") String subject);

    void insertExamScore(@Param("examScores") ExamScores examScores);

    Page<StudentExamVO> selectStudentExamsByInstructor(@Param("instructorId") String instructorId,
                                                       @Param("keyword") String keyword,
                                                       Page<StudentExamVO> objectPage);
}
