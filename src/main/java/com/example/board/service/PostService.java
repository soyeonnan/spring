package com.example.board.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.board.domain.Post;
import com.example.board.domain.User;
import com.example.board.repository.PostRepository;

@Service
public class PostService {

	@Autowired
	private PostRepository postRepository; // 의존성 주입 ->  서비스에서는 구현하기 어려워서 레파지토리 사용
	
	@Transactional
	public void insertPost(Post post, User writer) {
		post.setUser(writer);  // post에 setUser를 writer로 채움
		post.setCnt(0); // 자료형이 int라서 자동으로 0으로 들어가졌는데 intger면 null로 들어가서 이렇게 구현 필요
		
		postRepository.save(post); // 위의 정리 된 내용을 insert
	}
	
	@Transactional(readOnly = true) // (readOnly = true)-> 읽기 전용
	public List<Post> getPostList(){ // 전체 게시글 목록을 꺼내와주는 메서드
		return postRepository.findAll();
	}
	
}
