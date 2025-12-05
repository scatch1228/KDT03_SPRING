package edu.pnu.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import edu.pnu.domain.MemberDTO;
import edu.pnu.service.MemberService;
@RestController
@RequestMapping("/api")
public class MemberController {
	
	private MemberService memberService = new MemberService();
	
	@GetMapping("/member/")
	public List<MemberDTO> getAllMember(){
		return memberService.getAllMember();
	}	
	
	@GetMapping("/member/{id}")
	public MemberDTO getMemberById(@PathVariable Integer id) {
		return memberService.getMemberById(id);
	}
	
	//request param
	@GetMapping("/member")
	public MemberDTO getMember(@RequestParam Integer id, String name) {
		return memberService.getMember(id, name);
	}
	
	//model attribute
	@GetMapping("/member/dto")
	public MemberDTO getMemberByDto(@ModelAttribute MemberDTO dto) {
		return memberService.getMemberByDto(dto);
	}
	
	@PostMapping("/member")
	public MemberDTO postMember(@RequestBody MemberDTO dto) {
		return memberService.postMember(dto);
	}
	
	@PutMapping("/member/{id}")
	public MemberDTO putMember(@PathVariable Integer id, @RequestBody MemberDTO dto) {
		return memberService.putMember(id,dto);
	}
	
	@PatchMapping("/member/{id}")
	public MemberDTO patchMember(@PathVariable Integer id, @RequestBody MemberDTO dto) {
		return memberService.patchMember(id, dto);
	}
	
	@DeleteMapping("/member/{id}")
	public MemberDTO deleteMember(@PathVariable Integer id) {
		return memberService.deleteMember(id);
	}
}


