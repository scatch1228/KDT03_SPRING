package edu.pnu;

import java.util.Date;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import edu.pnu.domain.Member;
import edu.pnu.persistence.MemberRepository;

@SpringBootTest
public class MemberRepoTest {
	@Autowired
	private MemberRepository memberRepo;
	
	@Test
	public void testInsertMember() {
		Member member = new Member();
		member.setId(0);
		member.setName("Dooly");
		member.setPass("1234");
		member.setRegidate(new Date());
		memberRepo.save(member);
	}
}
