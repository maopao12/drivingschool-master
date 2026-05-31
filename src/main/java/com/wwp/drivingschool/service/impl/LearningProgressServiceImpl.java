package com.wwp.drivingschool.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wwp.drivingschool.common.Result;
import com.wwp.drivingschool.enums.CourseEnum;
import com.wwp.drivingschool.enums.StatusCode;
import com.wwp.drivingschool.mapper.CourseMapper;
import com.wwp.drivingschool.mapper.LearningProgressMapper;
import com.wwp.drivingschool.mapper.RegistrationsMapper;
import com.wwp.drivingschool.mapper.UserCourseMapper;
import com.wwp.drivingschool.pojo.LearningProgress;
import com.wwp.drivingschool.pojo.vo.LearningProgressVO;
import com.wwp.drivingschool.service.LearningProgressService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LearningProgressServiceImpl extends ServiceImpl<LearningProgressMapper, LearningProgress>
    implements LearningProgressService {

    private final LearningProgressMapper learningProgressMapper;
    private final RegistrationsMapper registrationMapper;
    private final CourseMapper courseMapper;
    private final UserCourseMapper userCourseMapper;

    @Override
    public void add(LearningProgress learningProgress) {
        learningProgressMapper.insert(learningProgress);
    }

    @Override
    public Result getByInstructorId(String instructorId, int page, int size) {
        return null;
    }

    @Override
    public Result getByName(String name, int page, int size,String courseName, String status) {

        Page<LearningProgress> learningProgressPage = new Page<>(page, size);
        Integer statusInt = !Objects.equals(status, "") && status != null ? Integer.parseInt(status) : null;
        IPage<LearningProgressVO> learningProgressVOIPage = learningProgressMapper.selectProgress(learningProgressPage, name, courseName, statusInt);
        return Result.success(learningProgressVOIPage);

    }

    @Override
    public Result addLearningHours(String userId, int hours,String courseName) {
        try {
            // Step 1: 获取 registration_id
            String registrationId = registrationMapper.selectRegistrationIdByUserId(userId);
            if (registrationId == null) {
                return Result.of(StatusCode.DATA_QUERY_FAILED,"未找到该用户的报名信息");
            }

            // Step 2: 根据 registration_id 和 course_name 查询学习进度
            LearningProgress progress = learningProgressMapper.selectByRegistrationIdAndCourseName(registrationId, courseName);
            if (progress == null) {
                return Result.of(StatusCode.DATA_QUERY_FAILED,"未找到对应课程的学习进度信息");
            }

            // Step 3: 计算新的完成学时
            int newCompletedHours = progress.getCompletedHours() + hours;
            int totalHours = progress.getTotalHours();

            if (newCompletedHours > totalHours) {
                newCompletedHours = totalHours;
            }

            // 更新学习进度表
            learningProgressMapper.updateCompletedHours(registrationId, courseName, newCompletedHours);

            // Step 4: 判断是否完成课程
            if (newCompletedHours >= totalHours) {
                // 查询课程表获取 course_id
                Long courseId = courseMapper.selectIdByName(courseName);
                if (courseId == null) {
                    return Result.of(StatusCode.DATA_QUERY_FAILED,"未找到课程：" + courseName);
                }

                // 更新 user_course 状态为已完成、进度为100%
                userCourseMapper.updateStatusAndProgress(
                        userId,
                        courseId,
                        2,
                        new BigDecimal("100.00")
                );
            }

            return Result.success("学习进度更新成功");

        } catch (Exception e) {
            return Result.of(StatusCode.DATA_UPDATE_FAILED, "学习进度更新失败：" + e.getMessage());
        }
    }

    @Override
    public List<LearningProgressVO> getFullProgressByRegistrationId(String registrationId) {
        List<LearningProgressVO> dbList = learningProgressMapper.getFullProgressByRegistrationId(registrationId);

        if (dbList.isEmpty()) {
            // 如果没有任何数据，直接返回四门课程为空的情况
            return buildEmptyProgressList();
        }

        // 提取用户信息
        String userId = dbList.get(0).getUserId();
        String userName = dbList.get(0).getUserName();

        // 构建 map: courseName -> VO
        Map<String, LearningProgressVO> progressMap = dbList.stream()
                .collect(Collectors.toMap(LearningProgressVO::getCourseName, Function.identity()));

        // 构建最终结果列表
        List<LearningProgressVO> result = new ArrayList<>();

        for (CourseEnum course : CourseEnum.values()) {
            LearningProgressVO vo = new LearningProgressVO();
            vo.setRegistrationId(registrationId);
            vo.setUserId(userId);
            vo.setUserName(userName);
            vo.setCourseName(course.getCourseName());
            vo.setTotalHours(course.getTotalHours());

            LearningProgressVO dbVo = progressMap.get(course.getCourseName());

            if (dbVo != null) {
                vo.setProgressId(dbVo.getProgressId());
                vo.setCompletedHours(dbVo.getCompletedHours());
                vo.setLastUpdated(dbVo.getLastUpdated());
            } else {
                vo.setCompletedHours(0);
                vo.setLastUpdated(null);
            }

            result.add(vo);
        }

        return result;
    }

    @Override
    public boolean saveOrUpdateProgress(String registrationId, String courseName, Integer addHours) {
        LearningProgress progress = learningProgressMapper.selectOne(
                new QueryWrapper<LearningProgress>()
                        .eq("registration_id", registrationId)
                        .eq("course_name", courseName)
        );

        if (progress == null) {
            // 没有记录，构造新数据插入
            progress = new LearningProgress();
            progress.setRegistrationId(registrationId);
            progress.setCourseName(courseName);

            // 初始已完成学时为传入值
            progress.setCompletedHours(addHours);

            CourseEnum courseEnum = CourseEnum.fromCourseName(courseName);
            if (courseEnum == null) {
                throw new IllegalArgumentException("无效课程名称：" + courseName);
            }
            progress.setTotalHours(courseEnum.getTotalHours());

            progress.setLastUpdated(new Date());

            return learningProgressMapper.insert(progress) > 0;

        } else {
            // 存在记录，累加已完成学时
            Integer current = progress.getCompletedHours();
            if (current == null) {
                current = 0;
            }

            // 累加并判断是否超过总学时
            int newCompletedHours =  addHours;
            if (newCompletedHours > progress.getTotalHours()) {
                newCompletedHours = progress.getTotalHours();
            }

            progress.setCompletedHours(newCompletedHours);
            progress.setLastUpdated(new Date());

            return learningProgressMapper.updateById(progress) > 0;
        }
    }

    // 构造空进度列表（无任何记录时使用）
    private List<LearningProgressVO> buildEmptyProgressList() {
        List<LearningProgressVO> emptyList = new ArrayList<>();
        for (CourseEnum course : CourseEnum.values()) {
            LearningProgressVO vo = new LearningProgressVO();
            vo.setCourseName(course.getCourseName());
            vo.setTotalHours(course.getTotalHours());
            vo.setCompletedHours(0);
            vo.setLastUpdated(null);
        }
        return emptyList;
    }

}
