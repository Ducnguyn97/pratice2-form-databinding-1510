package com.codegym.pratice2_form_databinding_1510.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@EnableWebMvc
@ComponentScan(basePackages = {"com.codegym.pratice2_form_databinding_1510"})
public class WebMvcConfig implements WebMvcConfigurer {
    @Override
    public void configureViewResolvers(org.springframework.web.servlet.config.annotation.ViewResolverRegistry registry) {
        registry.jsp("/WEB-INF/views/", ".jsp");
    }

}
