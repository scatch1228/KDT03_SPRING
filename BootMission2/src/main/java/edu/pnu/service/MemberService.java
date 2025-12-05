package edu.pnu.service;

import edu.pnu.domain.MemberDTO;

import java.util.ArrayList;
import java.util.List;

public class MemberService {
	private List<MemberDTO> list = new ArrayList<>();
	
	public MemberService() {
		for(int i=1; i<=10; i++) {
			list.add(MemberDTO.builder()
					.id(i)
					.name(i+"호기")
					.pass("pass"+i)
					.build()
					);
		}
	}

	public List<MemberDTO> getAllMember() {
		return list;
	}

	public MemberDTO getMemberById(Integer id) {
		for(MemberDTO dto : list) {
			if (dto.getId().equals(id))
				return dto;
		}
		
		return null;
	}

	public MemberDTO getMember(Integer id, String name) {
		for(MemberDTO dto : list) {
			if (dto.getId().equals(id) || dto.getName().equals(name))
				return dto;
		}
		return null;
	}

	public MemberDTO getMemberByDto(MemberDTO dto) {
		for(MemberDTO ldto : list) {
			if (ldto.getId().equals(dto.getId()) || 
					ldto.getName().equals(dto.getName()) || 
					ldto.getPass().equals(dto.getPass()))
				return ldto;
		}
		return null;
	}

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

	public MemberDTO putMember(Integer id, MemberDTO dto) {
		if (getMemberById(id) == null)
			return null;
		
		for(int i=0; i<list.size(); i++) {
			if (list.get(i).getId().equals(id)) {
				dto.setId(id);
				list.set(i, dto);
				dto = list.get(i);
				break;
			}
		}	
		return dto;
	}

	public MemberDTO patchMember(Integer id, MemberDTO dto) {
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

	public MemberDTO deleteMember(Integer id) {
		if (getMemberById(id) == null)
			return null;
		MemberDTO dto = getMemberById(id);
		list.remove(dto);
		return dto;
	}
}


