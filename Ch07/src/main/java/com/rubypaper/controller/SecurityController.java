package com.rubypaper.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SecurityController {
	@GetMapping("/")
	public String index() {
		System.out.println("REQUEST INDEX");
		return "index";
	}
	@GetMapping("/member")
	public void member() {
		System.out.println("REQUEST MEMBER");
	}
	@GetMapping("/manager")
	public void manager() {
		System.out.println("REQUEST MANAGER");
	}
	@GetMapping("/admin")
	public void admin() {
		System.out.println("REQUEST ADMIN");
	}
}
