package com.DV.Interceptor.Interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;



@Component
public class LoggingInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler) {

        HandlerMethod method=(HandlerMethod) handler;
        System.out.println("Before Controller");


        System.out.println("request Uri " + request.getRequestURI());
        System.out.println("request HTTP Method " + request.getMethod());

        System.out.println("request Parameter " + request.getQueryString());
        System.out.println("client ip " + request.getRemoteAddr());
        System.out.println("request token" + request.getHeader("token"));

        if (handler instanceof HandlerMethod handlerMethod){
            System.out.println("Controller" + handlerMethod.getBeanType().getName());
            System.out.println("method of contriller " + handlerMethod.getMethod().getName());
        }
        return true;
    }

//    @Override
//    public void postHandle(
//            HttpServletRequest request,
//            HttpServletResponse response,
//            Object handler,
//            ModelAndView modelAndView) {
//
//        System.out.println("After Controller");
//    }

    @Override
    public void afterCompletion(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler,
            Exception ex) {

        System.out.println(response.getStatus());
        System.out.println("Request Completed");
    }
}