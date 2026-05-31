package com.wwp.drivingschool.mapper;

import com.wwp.drivingschool.pojo.UserLessonProgress;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
* @author Administrator
* @description 针对表【user_lesson_progress(用户课时学习进度表)】的数据库操作Mapper
* @createDate 2025-05-16 14:58:51
* @Entity com.wwp.drivingschool.pojo.UserLessonProgress
*/
@Mapper
public interface UserLessonProgressMapper extends BaseMapper<UserLessonProgress> {

}




