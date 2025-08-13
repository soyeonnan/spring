package com.example.board.cotroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.board.domain.Post;
import com.example.board.domain.ResponseDTO;
import com.example.board.domain.User;
import com.example.board.repository.PostRepository;
import com.example.board.service.PostService;

import jakarta.servlet.http.HttpSession;

@Controller
public class PostController {
	
	@Autowired
	private PostService postService; // 객체 주입
	
	@GetMapping("/post/insert")
	public String insert() {
		return "post/insertPost";
	}
	
	@PostMapping("/post")
	@ResponseBody
	public ResponseDTO<?> insertPost(@RequestBody Post post, HttpSession session) {
		User writer = (User)session.getAttribute("principal");
		
//		System.out.println(writer.toString());	-> 잘 들어왔나 확인용
//		System.out.println(post.toString());
		
		postService.insertPost(post, writer);
		
		return new ResponseDTO<>(HttpStatus.OK.value(),"새 게시글 등록 완료");

	}
	
	@GetMapping("/")
	public String index(Model model) {
		List<Post> list = postService.getPostList();
		
		model.addAttribute("postList",list);
		
		return "index"; // 확장자가 알아서 지정해주기 때문에 파일명만 적어주면 됨(경로가 길어지면 경로적기)
	}
	
}
