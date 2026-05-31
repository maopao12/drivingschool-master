package com.wwp.drivingschool.mapper;

import com.wwp.drivingschool.pojo.CourseChapter;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author Administrator
* @description 针对表【course_chapter(课程章节表)】的数据库操作Mapper
* @createDate 2025-05-16 14:58:34
* @Entity com.wwp.drivingschool.pojo.CourseChapter
*/
@Mapper
public interface CourseChapterMapper extends BaseMapper<CourseChapter> {

    List<CourseChapter> selectByCourseId(@Param("courseId") String courseId);
}




