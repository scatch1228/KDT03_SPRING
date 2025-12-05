package com.rubypaper.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rubypaper.domain.BoardVO;

@RestController
public class BoardController {
	public BoardController() {
		System.out.println("===> BoardController 생성!");
	}
	
	@GetMapping("/hello")
	public String hello(String name) {
		return "hello, "+name;
	}
	
	@GetMapping("/getBoard")
	public BoardVO getBoard() {
		BoardVO board = new BoardVO();
		board.setSeq(1);
		board.setTitle("test title...");
		board.setWriter("test writer...");
		board.setContent("test content...");
		board.setCreateDate(new Date());
		board.setCnt(0);
		
		return board;
	}
	@GetMapping("/getBoardList")
	public List<BoardVO> getBoardList() {
		List<BoardVO> boardList = new ArrayList<>();
		
		for(int i=0; i<10; i++) {
		BoardVO board = new BoardVO();
		board.setSeq(i);
		board.setTitle("test title..."+i);
		board.setWriter("test writer..."+i);
		board.setContent("test content..."+i);
		board.setCreateDate(new Date());
		board.setCnt(0);
		
		boardList.add(board);
		}
		return boardList;
	}
}
