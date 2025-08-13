package com.example.board.config;

import org.springframework.web.servlet.HandlerInterceptor;

import com.example.board.domain.User;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


public class AuthInterceptor implements HandlerInterceptor{

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {

		HttpSession session = request.getSession();
		
		User principal = (User)session.getAttribute("principal"); // 세션에 정보가 있으면 꺼내고 없으면 null(오브젝트 형태)
		
		if( principal == null ) {
			response.sendRedirect("/auth/login"); // 없으면 로그인 페이지로 넘어가라
		}
		
		return true; // 리턴 타입이 블린이라서 트루를 리턴해줌
		
		
	}
	
}
