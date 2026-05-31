package com.wwp.drivingschool.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wwp.drivingschool.pojo.UserCourse;
import com.wwp.drivingschool.service.UserCourseService;
import com.wwp.drivingschool.mapper.UserCourseMapper;
import org.springframework.stereotype.Service;

/**
* @author Administrator
* @description 针对表【user_course(用户课程关系表)】的数据库操作Service实现
* @createDate 2025-05-16 14:58:48
*/
@Service
public class UserCourseServiceImpl extends ServiceImpl<UserCourseMapper, UserCourse>
    implements UserCourseService{

}




