package com.wwp.drivingschool.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.wwp.drivingschool.common.Result;
import com.wwp.drivingschool.pojo.ExamScores;
import com.wwp.drivingschool.pojo.dto.StudentExamQueryDTO;
import com.wwp.drivingschool.pojo.vo.StudentExamVO;

import java.time.LocalDate;
import java.util.List;

public interface ExamScoresService extends IService<ExamScores> {

    void add(ExamScores examScores);

    Result getByInstructorId(String instructorId, int page, int size);

    Result getByName(String name, int page, int size, String subject, String status, LocalDate startDate, LocalDate endDate);

    List<ExamScores> getExamScoresByRegistrationIdAndSubject(String registrationId, String subject);

    Page<StudentExamVO> getStudentExamsByInstructor(StudentExamQueryDTO dto);
}
