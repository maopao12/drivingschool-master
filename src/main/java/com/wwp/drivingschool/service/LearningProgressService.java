package com.wwp.drivingschool.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.wwp.drivingschool.common.Result;
import com.wwp.drivingschool.pojo.LearningProgress;
import com.wwp.drivingschool.pojo.vo.LearningProgressVO;

import java.util.List;

public interface LearningProgressService extends IService<LearningProgress> {
    void add(LearningProgress learningProgress);

    Result getByInstructorId(String instructorId, int page, int size);

    Result getByName(String name, int page, int size,String courseName, String status);

    Result addLearningHours(String userId, int hours,String courseName);

    List<LearningProgressVO> getFullProgressByRegistrationId(String registrationId);

    boolean saveOrUpdateProgress(String registrationId, String courseName, Integer addHours);
}
