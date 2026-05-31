package com.wwp.drivingschool.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.wwp.drivingschool.pojo.UserCourse;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.math.BigDecimal;

/**
* @author Administrator
* @description 针对表【user_course(用户课程关系表)】的数据库操作Mapper
* @createDate 2025-05-16 14:58:48
* @Entity com.wwp.drivingschool.pojo.UserCourse
*/
@Mapper
public interface UserCourseMapper extends BaseMapper<UserCourse> {

    @Select("SELECT COUNT(*) FROM user_course WHERE course_id = #{courseId}")
    int countByCourseId(Long id);

    @Update("UPDATE user_course SET status = #{i}, progress = #{bigDecimal}, finish_time = NOW() " +
            "WHERE user_id = #{userId} AND course_id = #{courseId}")
    void updateStatusAndProgress(@Param("userId") String userId,
                                 @Param("courseId") Long courseId,
                                 @Param("i")int i,
                                 @Param("bigDecimal") BigDecimal bigDecimal);
}




