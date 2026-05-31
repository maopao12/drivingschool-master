package com.wwp.drivingschool.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wwp.drivingschool.pojo.Course;
import com.baomidou.mybatisplus.extension.service.IService;
import com.wwp.drivingschool.pojo.dto.CourseDTO;

/**
* @author Administrator
* @description 针对表【course(课程信息表)】的数据库操作Service
* @createDate 2025-05-16 14:56:52
*/
public interface CourseService extends IService<Course> {

    Page<Course> getCoursesPage(int pageNum, int pageSize, String name);

    Page<Course> pageQueryCourses(int pageNum, int pageSize, String name, Integer status);

    void addCourse(CourseDTO dto);

    void updateCourseStatus(Course course);

    boolean deleteCourseById(Long id);
}
