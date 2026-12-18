package com.DV.Interceptor.Config;


import com.DV.Interceptor.Interceptor.LoggingInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
 import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class webConfig implements WebMvcConfigurer {

    @Autowired
    private LoggingInterceptor loggingInterceptor;

    public void AddInterceptor(InterceptorRegistry registry){
        registry.addInterceptor(loggingInterceptor)
                .addPathPatterns("/**");
    }
}
