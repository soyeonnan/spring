package com.example.board.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration // 환경설정 클래스 (스웨거 기본 환경 설정)
public class SwaggerConfig {
	
	@Bean // 스프링이 한번 실행됐을 때 알아서 실행
	OpenAPI openAPI() {
		return new OpenAPI().components( new Components() ).info( apiInfo() );
	}
	
	private Info apiInfo() {
		// 정보를 리턴시켜주는 메서드
		return new Info()
				.title("연습용 API 문서") // 제목
				.description("이거는 스웨거로 api 문서를 만들어보는걸 연습해보는거 입니다.") // 내용
				.version("0.0.1"); // 버전
				
	}
}
