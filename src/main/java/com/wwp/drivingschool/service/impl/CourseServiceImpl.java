package com.wwp.drivingschool.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wwp.drivingschool.mapper.UserCourseMapper;
import com.wwp.drivingschool.pojo.Course;
import com.wwp.drivingschool.pojo.dto.CourseDTO;
import com.wwp.drivingschool.service.CourseService;
import com.wwp.drivingschool.mapper.CourseMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Date;

/**
* @author Administrator
* @description 针对表【course(课程信息表)】的数据库操作Service实现
* @createDate 2025-05-16 14:56:52
*/
@Service
@RequiredArgsConstructor
public class CourseServiceImpl extends ServiceImpl<CourseMapper, Course>
    implements CourseService{

    private final CourseMapper courseMapper;
    private final UserCourseMapper userCourseMapper;

    @Override
    public Page<Course> getCoursesPage(int pageNum, int pageSize, String name) {
        QueryWrapper<Course> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("status", 1);
        if (StringUtils.hasText(name)) {
            queryWrapper.like("name", name);
        }
        return courseMapper.selectPage(new Page<>(pageNum, pageSize), queryWrapper);
    }

    @Override
    public Page<Course> pageQueryCourses(int pageNum, int pageSize, String name, Integer status) {
        QueryWrapper<Course> queryWrapper = new QueryWrapper<>();
        if (StringUtils.hasText(name)) {
            queryWrapper.like("name", name);
        }
        if (status != null) {
            queryWrapper.eq("status", status);
        }
        return courseMapper.selectPage(new Page<>(pageNum, pageSize), queryWrapper);
    }

    @Override
    public void addCourse(CourseDTO dto) {
        courseMapper.insertCourse(dto);
    }

    @Override
    public void updateCourseStatus(Course course) {
        courseMapper.updateStatusById(course);
    }

    @Override
    public boolean deleteCourseById(Long id) {
        int rows = courseMapper.deleteById(id);
        return rows > 0;
    }
}




