package com.wwp.drivingschool.service;

import com.wwp.drivingschool.pojo.CourseLesson;
import com.baomidou.mybatisplus.extension.service.IService;
import com.wwp.drivingschool.pojo.dto.CourseLessonDTO;
import com.wwp.drivingschool.pojo.dto.CourseLessonUpdateDTO;

import java.util.List;

/**
* @author Administrator
* @description 针对表【course_lesson(课程内容表)】的数据库操作Service
* @createDate 2025-05-16 14:58:38
*/
public interface CourseLessonService extends IService<CourseLesson> {

    List<CourseLesson> getLessonsByChapterId(Long chapterId);

    void deleteLessonById(Long id);

    void addCourseLesson(CourseLessonDTO dto);

    void updateCourseLesson(CourseLessonUpdateDTO dto);
}
