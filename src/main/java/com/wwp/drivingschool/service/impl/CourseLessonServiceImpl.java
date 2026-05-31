package com.wwp.drivingschool.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wwp.drivingschool.pojo.CourseLesson;
import com.wwp.drivingschool.pojo.dto.CourseLessonDTO;
import com.wwp.drivingschool.pojo.dto.CourseLessonUpdateDTO;
import com.wwp.drivingschool.service.CourseLessonService;
import com.wwp.drivingschool.mapper.CourseLessonMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

/**
* @author Administrator
* @description 针对表【course_lesson(课程内容表)】的数据库操作Service实现
* @createDate 2025-05-16 14:58:38
*/
@Service
@RequiredArgsConstructor
public class CourseLessonServiceImpl extends ServiceImpl<CourseLessonMapper, CourseLesson>
    implements CourseLessonService{

    private final CourseLessonMapper lessonMapper;

    @Override
    public List<CourseLesson> getLessonsByChapterId(Long chapterId) {
        if (chapterId == null || chapterId <= 0) {
            throw new IllegalArgumentException("章节ID不能为空");
        }
        return lessonMapper.selectByChapterId(chapterId);
    }

    @Override
    public void deleteLessonById(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("课时ID非法");
        }
        CourseLesson lesson = lessonMapper.selectById(id);
        if (lesson == null) {
            throw new IllegalArgumentException("找不到该课时");
        }
        lessonMapper.deleteById(id);
    }

    @Transactional
    @Override
    public void addCourseLesson(CourseLessonDTO dto) {
        Integer maxSort = lessonMapper.getMaxSortByChapterId(dto.getChapterId());
        int nextSort = (maxSort == null ? 0 : maxSort) + 1;
        CourseLesson lesson = new CourseLesson();
        lesson.setChapterId(dto.getChapterId());
        lesson.setTitle(dto.getTitle());
        lesson.setContentType(dto.getContentType());
        lesson.setContentUrl(dto.getContentUrl());
        lesson.setSort(nextSort);
        lessonMapper.insert(lesson);
    }

    @Override
    public void updateCourseLesson(CourseLessonUpdateDTO dto) {
        CourseLesson lesson = lessonMapper.selectById(dto.getId());
        if (lesson == null) {
            throw new IllegalArgumentException("找不到该课时");
        }
        if (dto.getTitle() != null) {
            lesson.setTitle(dto.getTitle());
        }
        if (dto.getContentType() != null) {
            lesson.setContentType(dto.getContentType());
        }
        if (dto.getContentUrl() != null) {
            lesson.setContentUrl(dto.getContentUrl());
        }
        // 如果有传 sort，则更新；否则保持原值
        if (dto.getSort() != null) {
            lesson.setSort(dto.getSort());
        }
        lessonMapper.updateById(lesson);
    }
}




