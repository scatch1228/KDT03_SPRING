package edu.pnu.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.pnu.domain.MemberDTO;
@RestController
@RequestMapping("/api")
public class MemberController {
	private List<MemberDTO> list = new ArrayList<>();
	
	public MemberController() {
		for(int i=1; i<=10; i++) {
			list.add(MemberDTO.builder()
					.id(i)
					.name(i+"호기")
					.pass("pass"+i)
					.build()
					);
		}
	}
	
	@GetMapping("/member")
	public List<MemberDTO> getAllMember(){
		return list;
	}
	
	@GetMapping("/member/{id}")
	public MemberDTO getMemberById(@PathVariable Integer id) {
		for(MemberDTO dto : list) {
			if (dto.getId().equals(id))
				return dto;
		}
		
		return null;
	}
	
	@PostMapping("/member")
	public MemberDTO postMember(MemberDTO dto) {
		Integer max=0;
		for(MemberDTO mdto : list) {
			if(mdto.getId() >= max)
				max=mdto.getId();
		}
		dto.setId(max+1);
		list.add(dto);
		
		return dto;
	}
	
	@PutMapping("/member/{id}")
	public MemberDTO putMember(@PathVariable Integer id, MemberDTO dto) {
		if (getMemberById(id) == null)
			return null;
		
		for(int i=0; i<list.size(); i++) {
			if (list.get(i).getId().equals(id)) {
				list.set(i, dto);
			}
		}		
		
		return dto;
	}
	
	@PatchMapping("/member/{id}")
	public MemberDTO patchMember(@PathVariable Integer id, MemberDTO dto) {
		if (getMemberById(id) == null)
			return null;
		
		for(MemberDTO mdto : list) {
			if (mdto.getId().equals(id)) {
				if(dto.getName() != null)
					mdto.setName(dto.getName());
				if(dto.getPass() != null)
					mdto.setPass(dto.getPass());
				dto = mdto;
			}
		}		
		
		return dto;
	}
	
	@DeleteMapping("/member/{id}")
	public MemberDTO deleteMember(@PathVariable Integer id) {
		if (getMemberById(id) == null)
			return null;
		MemberDTO dto = getMemberById(id);
		list.remove(dto);
	
		return dto;
	}
}
