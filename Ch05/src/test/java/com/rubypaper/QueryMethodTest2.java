package com.rubypaper;

import java.util.Date;
import java.util.List;
import java.util.Random;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.rubypaper.domain.Board;
import com.rubypaper.persistence.BoardRepository;

@SpringBootTest
public class QueryMethodTest2 {
	@Autowired
	private BoardRepository boardRepo;
	/*
	@BeforeAll
	static void dataPrepare(@Autowired BoardRepository boardRepo) {
		System.out.println("dataPrepare()");
		Random rd = new Random(17);
		for(int i=1; i<=100; i++) {
			Board board = new Board();
			long j = rd.nextLong(101);
			board.setTitle("Test Title"+i);
			board.setWriter("Writer");
			board.setContent("Content"+i);
			board.setCreateDate(new Date());
			board.setCnt(j);
			boardRepo.save(board);
		}
	}
	
	
	@Test
	public void testByTitleContaining() {
		List<Board> list = boardRepo.findByTitleContaining("1");
		System.out.println("result: title LIKE 1 ");
		for(Board board : list)
			System.out.println("----> " + board.toString());
	}
	
	@Test
	public void testByTitleContainingAndCntGT() {
		List<Board> list = boardRepo.findByTitleContainingAndCntGreaterThan("1", 50L);
		System.out.println("result: title LIKE 1 AND cnt > 50");
		for(Board board : list)
			System.out.println("----> " + board.toString());
	}
	
	@Test
	public void testByCntBW() {
		List<Board> list = boardRepo.findByCntBetweenOrderBySeqDesc(10L, 50L);
		System.out.println("result: cnt BETWEEN 10 AND 50");
		for(Board board : list)
			System.out.println("----> " + board.toString());
	}
	
	*/
}
