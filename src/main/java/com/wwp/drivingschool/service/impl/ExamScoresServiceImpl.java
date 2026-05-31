package com.wwp.drivingschool.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wwp.drivingschool.common.Result;
import com.wwp.drivingschool.mapper.ExamScoresMapper;
import com.wwp.drivingschool.mapper.RegistrationsMapper;
import com.wwp.drivingschool.mapper.UsersMapper;
import com.wwp.drivingschool.pojo.ExamScores;
import com.wwp.drivingschool.pojo.dto.StudentExamQueryDTO;
import com.wwp.drivingschool.pojo.vo.ExamScoresVO;
import com.wwp.drivingschool.pojo.vo.StudentExamVO;
import com.wwp.drivingschool.service.ExamScoresService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ExamScoresServiceImpl extends ServiceImpl<ExamScoresMapper, ExamScores>
    implements ExamScoresService{

    private final ExamScoresMapper examScoresMapper;

    private final UsersMapper usersMapper;

    private final RegistrationsMapper registrationsMapper;

    @Override
    public void add(ExamScores examScores) {
        examScoresMapper.insertExamScore(examScores);
    }

    @Override
    public Result getByInstructorId(String instructorId, int page, int size) {
        //TODO查询某教练下的学生（待实现）
        return null;
    }

    @Override
    public Result getByName(String name, int page, int size, String subject, String status, LocalDate startTime, LocalDate endTime) {

        Page<ExamScores> examScoresPage = new Page<>(page, size);
//        LambdaQueryWrapper<ExamScores> wrapper = new LambdaQueryWrapper<>();
//        wrapper.like(ExamScores::getUserName, name);
//        wrapper.eq(ExamScores::getSubject, subject);
//        wrapper.eq(ExamScores::getStatus, status);
        IPage<ExamScoresVO> examScoresIPage = examScoresMapper.selectScores(examScoresPage, name, subject, status, startTime, endTime);
        return Result.success(examScoresIPage);

        //根据姓名查询学生考试成绩
    }

    @Override
    public List<ExamScores> getExamScoresByRegistrationIdAndSubject(String registrationId, String subject) {
        return examScoresMapper.selectExamScoresByRegistrationIdAndSubject(registrationId, subject);
    }

    @Override
    public Page<StudentExamVO> getStudentExamsByInstructor(StudentExamQueryDTO dto) {
        return  examScoresMapper.selectStudentExamsByInstructor(
                dto.getInstructorId(),
                dto.getKeyword(),
                new Page<>(dto.getPage(), dto.getSize())
        );

    }


}
