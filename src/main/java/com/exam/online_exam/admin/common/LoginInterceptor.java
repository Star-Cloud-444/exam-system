package com.exam.online_exam.admin.common;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class LoginInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        if (request.getRequestURI().contains("/user/login")){
            return true;

        }
        String token = request.getHeader("Authorization");
        if (token != null && token.isBlank()){
            response.setContentType("application/json;charset=utf-8");
            new ObjectMapper().writeValue(response.getWriter(),Result.noLogin());
            return false;
        }
        return true;
    }
}
