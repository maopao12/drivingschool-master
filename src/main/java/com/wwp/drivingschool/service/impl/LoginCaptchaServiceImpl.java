package com.wwp.drivingschool.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wwp.drivingschool.pojo.LoginCaptcha;
import com.wwp.drivingschool.service.LoginCaptchaService;
import com.wwp.drivingschool.mapper.LoginCaptchaMapper;
import org.springframework.stereotype.Service;

/**
* @author Administrator
* @description 针对表【login_captcha(登录用加减法验证码表)】的数据库操作Service实现
* @createDate 2025-05-15 15:30:18
*/
@Service
public class LoginCaptchaServiceImpl extends ServiceImpl<LoginCaptchaMapper, LoginCaptcha>
    implements LoginCaptchaService{

}




