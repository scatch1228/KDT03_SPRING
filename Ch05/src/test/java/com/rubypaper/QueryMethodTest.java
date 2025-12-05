package com.rubypaper;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Random;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import com.rubypaper.domain.Board;
import com.rubypaper.persistence.BoardRepository;

@SpringBootTest
public class QueryMethodTest {
	@Autowired
	private BoardRepository boardRepo;
	/*
	@BeforeAll
	static void dataPrepare(@Autowired BoardRepository boardRepo) {
		System.out.println("dataPrepare()");
		for(int i=1; i<=200; i++) {
			Board board = new Board();
			board.setTitle("Test Title"+i);
			board.setWriter("Writer"+i);
			board.setContent("Content"+i);
			board.setCreateDate(new Date());
			board.setCnt(0L);
			boardRepo.save(board);
		}
	}
	
	@Test
	public void testFindByTitle() {
		List<Board> boardList = boardRepo.findByTitle("Test Title10");
		System.out.println("result");
		for(Board board : boardList)
			System.out.println("----> " + board.toString());
	}
	
	@Test
	public void testByContentContaining() {
		List<Board> list = boardRepo.findByContentContaining("17");
		System.out.println("result");
		for(Board board : list)
			System.out.println("----> " + board.toString());
	}
	
	@BeforeAll
	static void dataPrepare(@Autowired BoardRepository boardRepo) {
		System.out.println("dataPrepare()");
		List<Board> list = boardRepo.findByTitleContainingOrContentContaining("16","16");
		int i = 17;
		for(Board board : list) {
			board.setContent("Content"+i++);
			boardRepo.save(board);
		}
	}
	
	@BeforeAll
	static void dataPrepare(@Autowired BoardRepository boardRepo) {
		System.out.println("dataPrepare()");
		Random rd = new Random(1);
		for(int i=1; i<=100; i++) {
			Board board = new Board();
			int j = rd.nextInt(101);
			board.setTitle("Test Title"+j);
			board.setWriter("Writer");
			board.setContent("Content"+j);
			board.setCreateDate(new Date());
			board.setCnt(0L);
			boardRepo.save(board);
		}
	}
	
	@Test
	public void testByTitleContentContaining() {
		List<Board> list = boardRepo.findByTitleContainingOrContentContaining("17","17");
		System.out.println("result");
		for(Board board : list)
			System.out.println("----> " + board.toString());
	}
	
	@Test
	public void testByTitleContentContaining() {
		List<Board> list = boardRepo.findByTitleContainingOrContentContaining("17","17");
		System.out.println("result");
		for(Board board : list)
			System.out.println("----> " + board.toString());
	}
	
	
	@Test
	public void testFindByTitleContaining() {
		Pageable paging = PageRequest.of(9, 5, Sort.Direction.DESC, "seq");
		
		Page<Board> page = boardRepo.findByTitleContaining("Title", paging);
		System.out.println("PAGE SIZE : " + page.getSize());
		System.out.println("TOTAL PAGES : " + page.getTotalPages());
		System.out.println("TOTAL COUNT : " + page.getTotalElements());
		System.out.println("NEXT : " + page.nextPageable());
		
		List<Board> list = page.getContent();
		System.out.println("result: paging applied");
		for(Board board : list)
			System.out.println("----> " + board.toString());
	}
	
	
	@Test
	public void testQueryAnnotationTest1() {
		List<Board> list = boardRepo.queryAnnotationTest1("Test Title10");
		System.out.println("result: QueryAnnotation1");
		for(Board board : list)
			System.out.println("----> " + board.toString());
	}

	@Test
	public void testQueryAnnotationTest2() {
		List<Board> list = boardRepo.queryAnnotationTest2("Test Title6");
		System.out.println("result: QueryAnnotation2");
		for(Board board : list)
			System.out.println("----> " + board.toString());
	}
	
	@Test
	public void testQueryAnnotationTest3() {
		List<Object[]> list = boardRepo.queryAnnotationTest3("Test Title9");
		System.out.println("result: QueryAnnotation3");
		for(Object[] board : list)
			System.out.println("----> " + Arrays.toString(board));
	}
	

	@Test
	public void testQueryAnnotationTest4() {
		Pageable paging = PageRequest.of(9, 5, Sort.Direction.DESC, "seq");
		List<Board> list = boardRepo.queryAnnotationTest4(paging);
		System.out.println("result: QueryAnnotation3");
		for(Board board : list)
			System.out.println("----> " + board.toString());
	}
	*/
}