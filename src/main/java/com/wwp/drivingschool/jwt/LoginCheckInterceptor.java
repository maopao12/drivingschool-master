package com.wwp.drivingschool.jwt;

import com.alibaba.fastjson.JSONObject;

import com.wwp.drivingschool.common.Result;
import com.wwp.drivingschool.util.JwtUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;
@Slf4j
@Component
public class LoginCheckInterceptor implements HandlerInterceptor {

    @Override//目标资源运行前运行，true=放行，false=不放行
    public boolean preHandle(HttpServletRequest req, HttpServletResponse resp, Object handler) throws Exception {
        String url=req.getRequestURL().toString();
        log.info("请求的url:{}",url);

        if (url.matches(".*/login/\\d+")) {
            log.info("登录操作：放行...");
            return true;
        }
        if (url.matches("http://localhost:3000/user/registerRole_2")) {
            log.info("注册操作：放行...");
            return true;
        }
       //放行OPTIONS请求
        String method = req.getMethod();
        if ("OPTIONS".equals(method)) {
            return true;
        }
        String jwt=req.getHeader("token");
        log.info(jwt);
        log.info("token");
        if (!StringUtils.hasLength(jwt)){
            log.info("请求头token为空，返回未登录信息");
            Result error= Result.error("NOT_LOGIN");
            //手动转换 对象--json ------>阿里巴巴fastJSON
            String notLogin= JSONObject.toJSONString(error);
            resp.getWriter().write(notLogin);
            return false;
        }
        try{
            JwtUtils.parseJWT(jwt);
        }catch (Exception e){
            e.printStackTrace();
            log.info("解析令牌失败，返回未登录的错误信息");
            Result error=Result.error("NOT_NULL");
            String notLogin= JSONObject.toJSONString(error);
            resp.getWriter().write(notLogin);
            return false;
        }
        log.info("令牌合法，放行");
        return true;
    }

    @Override//目标资源运行后运行
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
 /*       System.out.println("目标资源运行后运行...");*/
    }

    @Override//视图渲染完毕后运行，最后运行
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
     /*   System.out.println("视图渲染完毕后运行，最后运行...");*/
    }
}
