package com.rubypaper.controller;

import java.util.Date;
import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rubypaper.domain.Board;
import com.rubypaper.persistence.BoardRepository;
import com.rubypaper.persistence.DynamicBoardRepository;

import lombok.Data;

@Data
class BoardFilter {
	private String key;
	private String value;
	private Integer pageNum = 0;
	private Integer pageSize = 5;
}

@RestController
@RequestMapping("/test")
public class TestController {
	@Autowired
	private DynamicBoardRepository boardRepo;

	@GetMapping("/boardlist")
	public List<Board> getBoardList(BoardFilter bf) {
		if (bf.getKey() != null && bf.getValue() != null)
			return boardRepo.findAll();
			//pg237
		if (bf.getPageNum()==0)
			return boardRepo.findAll();
		
		return null;
	}
	
}

/*
@RestController
@RequestMapping("/api")
public class TestController {
	@Autowired
	private BoardRepository boardRepo;
	
	@GetMapping("/board")
	public List<Board> getBoards(){
		return boardRepo.findAll();
	}
	
 	@GetMapping("/board/{seq}")
	public Board getBoard(@PathVariable Long seq) {
 		try {
 		Board board = boardRepo.findById(seq).get();
 		return board;
 		} catch (NoSuchElementException e) {
 			Board err = new Board();
 			err.setCnt(-1L);
 			err.setWriter("그런 녀석은 없다!");
 			err.setTitle("그런 녀석은 없다!");
 			err.setContent("그런 녀석은 없다!");
 			return err;
 		} 
 	}
 	
	@PostMapping("/board")
	public Board postBoard(@RequestBody Board board) {
		board.setCreateDate(new Date());
		board.setCnt(0L);
		boardRepo.save(board);
 		return board;
 	}
	
	@PutMapping("/board/{seq}")
	public Board putBoard(@PathVariable Long seq, @RequestBody Board b) {
		b.setSeq(seq);
		return boardRepo.save(b);
 	}
	
	@PatchMapping("/board/{seq}")
	public Board patchBoard(@PathVariable Long seq, @RequestBody Board b) {
		Board board = boardRepo.findById(seq).get();
		board.updateBoard(b);
 		return boardRepo.save(board);
 	}
	
	@DeleteMapping("/board/{seq}")
	public Board deleteBoard(@PathVariable Long seq) {
		Board board = boardRepo.findById(seq).get();
		boardRepo.delete(board);
 		return board;
 	}
}
*/

