package com.example.board.domain;

import java.sql.Timestamp;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data // getter,setter
@NoArgsConstructor //생성자
@AllArgsConstructor // 생성자
@Entity
public class Post { // DB에 테이블 만드는 작업

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column (nullable = false, length = 100)
	private String title;
	
	@Lob // 커다란 데이터를 저장할 때 사용
	@Column (nullable = false, length = 100)
	private String content;
	
	@CreationTimestamp
	private Timestamp createDate;
	
	
	private int cnt;
	
	@ManyToOne(fetch = FetchType.EAGER) // Lazy는 필요 할 때만 유저정보를 가져오고 EAGER는 계속?동시? 가져옴
	// post가 앞,user가 뒤 -> post N : user 1
	
	@JoinColumn(name = "userid")
	private User user;
}
