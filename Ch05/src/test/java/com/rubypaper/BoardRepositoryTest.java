package com.rubypaper;

import java.util.Date;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.rubypaper.domain.Board;
import com.rubypaper.persistence.BoardRepository;

@SpringBootTest
public class BoardRepositoryTest {
	@Autowired
	private BoardRepository boardRepo;
	
	//@Test
	public void testInsertBoard() {
		Board board = new Board();
		board.setTitle("1st post");
//		board.setWriter("me");
		board.setContent("good");
		board.setCreateDate(new Date());
		board.setCnt(0L);
		boardRepo.save(board);
	}
	
	//@Test
	public void testGetBoard() {
		Board board = boardRepo.findById(1L).get();
		System.out.println(board);
	}
	
	@Test
	public void testUpdateBoard() {
		System.out.println("==View post #1==");
		Board board = boardRepo.findById(1L).get();
		System.out.println("==Edit title==");
		board.setTitle("title is editted22");
		boardRepo.save(board);
	}
}
