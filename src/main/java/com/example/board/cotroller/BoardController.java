package com.example.board.cotroller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class BoardController {

	@GetMapping("/")
	public String index() {
		return "index"; // 확장자가 알아서 지정해주기 때문에 파일명만 적어주면 됨(경로가 길어지면 경로적기)
	}
	
}
