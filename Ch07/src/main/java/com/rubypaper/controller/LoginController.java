package com.rubypaper.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {
	@GetMapping("/login")
	public void login() {
		System.out.println("REQUEST LOGIN");
	}
	@GetMapping("/loginSuccess")
	public void loginSuccess() {
		System.out.println("REQUEST LOGIN SUCCESS");
	}
	@GetMapping("/accessDenied")
	public void accessDenied() {
		System.out.println("ACCESS DENIED");
	}
}
