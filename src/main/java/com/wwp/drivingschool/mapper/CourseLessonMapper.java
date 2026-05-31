package com.wwp.drivingschool.mapper;

import com.wwp.drivingschool.pojo.CourseLesson;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
* @author Administrator
* @description 针对表【course_lesson(课程内容表)】的数据库操作Mapper
* @createDate 2025-05-16 14:58:38
* @Entity com.wwp.drivingschool.pojo.CourseLesson
*/
@Mapper
public interface CourseLessonMapper extends BaseMapper<CourseLesson> {

    List<CourseLesson> selectByChapterId(Long chapterId);

    @Select("SELECT MAX(sort) FROM course_lesson WHERE chapter_id = #{chapterId}")
    Integer getMaxSortByChapterId(@NotNull(message = "章节ID不能为空") Long chapterId);
}




