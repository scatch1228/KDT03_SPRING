/*
package edu.pnu.dao;

import java.sql.Statement;

import org.springframework.stereotype.Repository;

import edu.pnu.domain.MemberDTO;
@Repository
public class MemberDAO  extends LogDAO {
	
//	public MemberDAO(){
//		super();
//		System.out.println("MemberDAO다오!");
//	}//generator
	 
	public MemberDTO getMemberById(Integer id) {
		String query = "SELECT * FROM member WHERE id="+id;
		MemberDTO dto = new MemberDTO();
				
		try {
			pst = con.prepareStatement(query);
			rs = pst.executeQuery();
			
			if(rs.next()) {
				dto.setId(rs.getInt("id"));
				dto.setPass(rs.getString("pass"));
				dto.setName(rs.getString("name"));
				dto.setRegidate(rs.getDate("regidate"));
			}
			addLog("GET", query, "true");
		}
		catch (Exception e) {
			e.printStackTrace();
			addLog("GET", query, "fail");
		}
		
		return dto;
	}

	public MemberDTO getMemberByDto(MemberDTO idto) {
		String query = "SELECT * FROM member WHERE id="+ idto.getId();
		MemberDTO dto = new MemberDTO();
				
		try {
			pst = con.prepareStatement(query);
			rs = pst.executeQuery();
			
			if(rs.next()) {
				dto.setId(rs.getInt("id"));
				dto.setPass(rs.getString("pass"));
				dto.setName(rs.getString("name"));
				dto.setRegidate(rs.getDate("regidate"));
			}
			addLog("GET", query, "true");
		}
		catch (Exception e) {
			e.printStackTrace();
			addLog("GET", query, "fail");
		}
		return dto;
	}

	public MemberDTO postMember(MemberDTO dto) {
		String query = "INSERT INTO member (pass, name) VALUES (? , ?)";
		MemberDTO ndto = null;		
				
		try {
			pst = con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
			pst.setString(1, dto.getPass());
			pst.setString(2, dto.getName());
			query = pst.toString().substring(pst.toString().indexOf(":")+2);
			//System.out.println(query);
			int n = pst.executeUpdate();
			if(n==1) {
				rs = pst.getGeneratedKeys();
				if(rs.next()) {
					int id=rs.getInt(1);
					ndto = getMemberById(id);
				}
				addLog("POST", query, "true");
			}
		}
		catch (Exception e) {
			e.printStackTrace();
			addLog("POST", query, "fail");
		}		
		return ndto;
	}

	public MemberDTO putMember(Integer id, MemberDTO dto) {
		String query = "UPDATE member SET pass= ?, name=? WHERE id="+id;
		
		try {
			pst = con.prepareStatement(query);
			pst.setString(1, dto.getPass());
			pst.setString(2, dto.getName());
			query = pst.toString().substring(pst.toString().indexOf(":")+2);
			int n = pst.executeUpdate();
			if(n==1)
				addLog("PUT", query, "true");
		}
		catch (Exception e) {
			e.printStackTrace();
			addLog("PUT", query, "fail");
		}
		dto = getMemberById(id);		
		return dto;
	}

	public MemberDTO patchMember(Integer id, MemberDTO dto) {
		String query = "UPDATE member SET pass= ?, name=? WHERE id="+id;
		
		try {
			pst = con.prepareStatement(query);
			pst.setString(1, dto.getPass());
			pst.setString(2, dto.getName());
			query = pst.toString().substring(pst.toString().indexOf(":")+2);
			int n = pst.executeUpdate();
			if(n==1)
				addLog("PATCH", query, "true");
		}
		catch (Exception e) {
			e.printStackTrace();
			addLog("PATCH", query, "fail");
		}
		dto = getMemberById(id);		
		
		return dto;
	}

	public MemberDTO deleteMember(Integer id) {
		String query = "DELETE FROM member WHERE id="+id;
		MemberDTO dto = getMemberById(id);
		
		try {
			pst = con.prepareStatement(query);
			int n = pst.executeUpdate();	
			if(n==1)
				addLog("DELETE", query, "true");
		}
		catch (Exception e) {
			e.printStackTrace();
			addLog("DELETE", query, "fail");
		}
		
		return dto;		
	}
}//DAO class
*/

