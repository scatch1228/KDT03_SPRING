package com.rubypaper.persistence;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.BatchSize;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.EntityGraph.EntityGraphType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.rubypaper.domain.Board;
import com.rubypaper.domain.Member;

import jakarta.persistence.OneToMany;
import lombok.ToString;

public interface MemberRepository extends JpaRepository<Member, String>{
	@Query("SELECT m FROM Member m JOIN FETCH m.boardList")
	List<Member> getMembers();
	
	@EntityGraph(value = "Member.boardList", type = EntityGraphType.LOAD)
	@Query("SELECT m FROM Member m")
	List<Member> getMembesEG();
	
	@BatchSize(size = 3)
	@ToString.Exclude
	@OneToMany(mappedBy = "member") 
	List<Board> boardList = new ArrayList<>();
	
}
