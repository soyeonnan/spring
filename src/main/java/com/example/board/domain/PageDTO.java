package com.example.board.domain;

import org.springframework.data.domain.Page;

import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
public class PageDTO {
	
	private final int BLOCK_SIZE = 10; // 화면에 표시 할 페이지 개수 10개 
	
	private int startPage; // 해당 블록에 시작 번호
	private int endPage; // 해당 블록에 끝 번호
	private boolean prev, next; // 이전 블록, 다음 블록(BLOCK_SIZE단위)
	
	private int totalPages; // 전체 페이지 수 (보기 편하게 쓰려고 구현)
	private long totalElements; // 전체 레코드 수 -> 보기 편하게 쓰려고 구현 totalElements는 수많은 데이터가 들어가서 타입이 long임(리턴 타입이 long)
	private Page<Post> page; // 페이지 객체
	
	public PageDTO(Page<Post> page) {
		this.page = page;
		this.totalPages = page.getTotalPages(); 
		this.totalElements = page.getTotalElements();
		
		// 현재 페이지
		int currentPage = page.getNumber()+1; // 시작 번호가 0부터 시작해서 +1을 함
		
		this.endPage = (int) (Math.ceil(currentPage / (double)BLOCK_SIZE)) * BLOCK_SIZE;
		this.startPage = this.endPage - (BLOCK_SIZE - 1);
		
		if( this.totalPages < this.endPage )
			this.endPage = this.totalPages; // 예를 들어서 47이 끝 번호면 41~50 페이지 중 48,49,50페이지는 없는 번호라서 끝번호 보다 큰 숫자다? 끝번호로 봐꿔버려~(47)
		
		this.prev = this.startPage > 1; // 1보다 작으면 or 같으면 없음
		this.next = this.endPage < this.totalPages; // 이전, 다음 버튼이 보였다 숨겼다 구현
		
	}
}
