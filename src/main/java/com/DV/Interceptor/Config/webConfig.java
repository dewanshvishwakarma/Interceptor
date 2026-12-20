package com.DV.Interceptor.Config;

import com.DV.Interceptor.Interceptor.AuthenticationInterceptor;
import com.DV.Interceptor.Interceptor.ExecutionTimeInterceptor;
import com.DV.Interceptor.Interceptor.LoggingInterceptor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class webConfig implements WebMvcConfigurer {

    @Autowired
    private LoggingInterceptor loggingInterceptor;

    @Autowired
    private AuthenticationInterceptor authenticationInterceptor;

    @Autowired
    private ExecutionTimeInterceptor executionTimeInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {

        registry.addInterceptor(loggingInterceptor).order(1);
        registry.addInterceptor(authenticationInterceptor).order(2);
        registry.addInterceptor(executionTimeInterceptor).order(3);
     }
}