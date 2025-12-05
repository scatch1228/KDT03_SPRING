package com.rubypaper.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.rubypaper.domain.Board;
import com.rubypaper.service.BoardService;

@Controller
public class BoardController {
	
	@Autowired
	private BoardService boardService;
	
	@GetMapping("/getBoardList")
	public String getBoardList(Model model) {
		List<Board> boardList = boardService.getBoardList();
		/*
		List<Board> boardList = new ArrayList<>();
		for (long i = 1L; i <= 10L; i++) {
			boardList.add(Board.builder().seq(i).title("게시판프로그램테스트").writer("도우너").content("게시판프로그램테스트입니다...").build());
		}
		*/
		//boardList.sort((Board a, Board b)-> b.getSeq().compareTo(a.getSeq()) );
		model.addAttribute("boardList", boardList);
		return "getBoardList";
	}
	
	@GetMapping("/insertBoard")
	public String insertBoardView() {
		return "insertBoard";
	}
	@PostMapping("/insertBoard")
	public String insertBoardView(Board board) {
		boardService.insertBoard(board);
		return "redirect:getBoardList";
	}
	
	 @GetMapping("/getBoard")
	 public String getBoard(Board board, Model model) {
		 model.addAttribute("board", boardService.getBoard(board));
		 return "getBoard";
	 }
	 
	 @PostMapping("/updateBoard")
	 public String updateBoard(Board board) {
		 boardService.updateBoard(board);
		 return "redirect:getBoardList";
	 }
	 
	 @GetMapping("/deleteBoard")
	 public String deleteBoard(Board board) {
		 boardService.deleteBoard(board);
		 return "redirect:getBoardList";
	 }
}