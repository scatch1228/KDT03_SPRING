package com.rubypaper.domain;

//import javax.persistence.*;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Board implements Serializable {
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue//(strategy = GenerationType.IDENTITY)
	private Long seq;
	private String title;
	//private String writer;
	private String content;
	@Temporal(value = TemporalType.TIMESTAMP)
	private Date createDate;
	private Long cnt;
	
	@ToString.Exclude
	@JsonIgnore
	@ManyToOne(fetch=FetchType.EAGER)
	//@JoinColumn(name="MEMBER_ID", nullable = false)
	@JoinColumn(name = "mid")
	private Member member;
	
	public void setMember(Member member) {
		this.member = member;
		member.getBoardList().add(this);
	}
	
	public void updateBoard(Board b) {
		this.title = b.title !=null ? b.title : this.title;
		//this.writer = b.writer !=null ? b.writer : this.writer;
		this.content = b.content !=null ? b.content : this.content;		
	}
}
