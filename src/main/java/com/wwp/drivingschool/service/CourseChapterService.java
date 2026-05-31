package com.wwp.drivingschool.service;

import com.wwp.drivingschool.pojo.CourseChapter;
import com.baomidou.mybatisplus.extension.service.IService;
import com.wwp.drivingschool.pojo.dto.CourseChapterDTO;
import com.wwp.drivingschool.pojo.dto.CourseChapterUpdateDTO;

import java.util.List;

/**
* @author Administrator
* @description 针对表【course_chapter(课程章节表)】的数据库操作Service
* @createDate 2025-05-16 14:58:34
*/
public interface CourseChapterService extends IService<CourseChapter> {

    List<CourseChapter> getAllChapters(String courseId);

    void addCourseChapter(CourseChapterDTO dto);

    void updateCourseChapter(CourseChapterUpdateDTO dto);

    void deleteChapterById(Long id);
}
