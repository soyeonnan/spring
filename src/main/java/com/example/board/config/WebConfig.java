package com.example.board.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration // 환경설정 클래스라고 인식을 함
public class WebConfig implements WebMvcConfigurer{ // 스프링 프로젝트 전체 환경설정 클래스

	@Override
	public void addInterceptors(InterceptorRegistry registry) {

		registry.addInterceptor(new AuthInterceptor()).addPathPatterns("/","/post/**"); //만들어 둔 인터셉터 클래스를 가져옴 -> 로그인 안 하면 인덱스페이지를 못 감(로그인 페이지에 삶)
	}
	
	
	
	
}
