package com.example.librarymanagementsystemclient;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/index.html").addResourceLocations("classpath:/template/");
        registry.addResourceHandler("/books.html").addResourceLocations("classpath:/book/");
        registry.addResourceHandler("/borrow.html").addResourceLocations("classpath:/borrow/");
        registry.addResourceHandler("/borrowed.html").addResourceLocations("classpath:/borrow/");
        registry.addResourceHandler("/login.html").addResourceLocations("classpath:/login/");
        registry.addResourceHandler("/contact.html").addResourceLocations("classpath:/template/");
        registry.addResourceHandler("/register.html").addResourceLocations("classpath:/template/");
    }
}
