package edu.pnu.service;

import edu.pnu.dao.MemberDAO;
import edu.pnu.domain.MemberDTO;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class MemberService {
	@Autowired
	private MemberDAO dao;

	public List<MemberDTO> getAllMember() {
		List<MemberDTO> list = new ArrayList<>();
		
		String query = "select * from member";
		
		try {
			dao.pst = dao.con.prepareStatement(query);
			dao.rs = dao.pst.executeQuery();
			ResultSet rs = dao.rs;
			
			while(dao.rs.next()) {
				MemberDTO dto = new MemberDTO();
				dto.setId(rs.getInt("id"));
				dto.setPass(rs.getString("pass"));
				dto.setName(rs.getString("name"));
				dto.setRegidate(rs.getDate("regidate"));
				list.add(dto);
			}
			dao.addLog("GET", query,"true");
		}
		catch (Exception e) {
			e.printStackTrace();
			dao.addLog("GET", query,"false");
		}
		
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


