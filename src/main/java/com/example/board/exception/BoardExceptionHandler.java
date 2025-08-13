package com.example.board.exception;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;

@ControllerAdvice // 컨트롤러 클래스에서 발생하는 모든 예외를 대신 처리해주는 걸 도와주는 클래스(공통 예외 처리)
@RestController
public class BoardExceptionHandler {
	
	@ExceptionHandler(value = Exception.class) // Exception은 모든 발생하는 예외의 부모
	public String globalExceptionHandler(Exception e ) {
		return "<h1>"+e.getMessage() + "</h1>";
	}
	
}
