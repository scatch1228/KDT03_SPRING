package com.rubypaper.controller;

import java.sql.SQLException;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import com.rubypaper.exception.BoardNotFoundException;
@Controller
public class ExceptionController {
	@GetMapping("/boardError")
	public String boardError() {
		throw new BoardNotFoundException("No search result.");
	}

	@GetMapping("/illegalArgumentError")
	public String ellegalArgumentError() {
		throw new IllegalArgumentException("Illegal Argument.");
	}

	@GetMapping("/sqlError")
	public String sqlError() throws SQLException {
		throw new SQLException("Invalid SQL sytax.");
	}
	
	@ExceptionHandler(SQLException.class)
	 public String numberFormatError(SQLException exception, Model model) {
	model.addAttribute("exceptionMessage", exception.getMessage());
	model.addAttribute("stackTrace", exception.getStackTrace());
	 return "/errors/sqlError";
	 }
}
