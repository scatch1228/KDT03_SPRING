package edu.pnu.service;

import edu.pnu.domain.Member;
import edu.pnu.domain.MemberDTO;
import edu.pnu.persistence.MemberRepository;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class MemberService {
	@Autowired
	private MemberRepository memberRepo;

	public List<Member> getAllMember() {
		List<Member> list = new ArrayList<>();
		list = memberRepo.findAll();
		
		return list;
	}

	public MemberDTO getMemberById(Integer id) {
		return dao.getMemberById(id);
	}

	public MemberDTO postMember(MemberDTO dto) {
		return dao.postMember(dto);
	}

	public MemberDTO putMember(Integer id, MemberDTO dto) {
		return dao.putMember(id,dto);
	}

	public MemberDTO patchMember(Integer id, MemberDTO dto) {
		return dao.patchMember(id,dto);
	}

	public MemberDTO deleteMember(Integer id) {
		return dao.deleteMember(id);
	}
}


