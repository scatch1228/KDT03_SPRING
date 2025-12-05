package com.rubypaper;

import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.rubypaper.domain.Board;

public class JPAClient {
	public static void main(String[] args) 
		/*
	  //글쓰기
	  {
		// EntityManagerFactory생성
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("Ch04_1");
		
		// EntityManager생성
		EntityManager em = emf.createEntityManager();
		
		// Transaction 생성
		EntityTransaction tx = em.getTransaction();
		
		try {
			// Transaction start
			tx.begin();
			
			// DB에저장할객체생성
			Board board = new Board();
			board.setTitle("강릉 기차여행 + 발왕산 케이블카");
			board.setWriter("스마일여행사");
			board.setContent("1박2일");
			board.setCreateDate(new Date());
			board.setCnt(0L);

			// 글등록
			em.persist(board);
			
			// Transaction commit
			tx.commit();
			
		}
		
		catch (Exception e) {
			e.printStackTrace();
			// Transaction rollback
			tx.rollback();
			
		} finally {
			// 사용한리소스객체닫기
			em.close();
			emf.close();
		}
	}
	*/
	
	//검색하기1
	/*
	{
		// EntityManagerFactory생성
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("Ch04_1");
		
		// EntityManager생성
		EntityManager em = emf.createEntityManager();
		
		try {
			 // 글 상세 조회
			Board searchBoard = em.find(Board.class, 1L);
			System.out.println("---> " + searchBoard.toString());
		}
		
		catch (Exception e) {
			e.printStackTrace();
			
		} finally {
			// 사용한리소스객체닫기
			em.close();
			emf.close();
		}	
	}
	*/
	
	/*
	//검색하기2
	{
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("Ch04_1");
		EntityManager em = emf.createEntityManager();
		try {
			List<Board> list = em.createQuery("select b from Board b", Board.class).getResultList();
			list.stream().forEach(System.out::println);
			
			@SuppressWarnings("unchecked")
			List<Board> list1 = em.createNativeQuery("select * from board", Board.class).getResultList();
			list1.stream().forEach(System.out::println);
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
			em.close();
			emf.close();
		}
	}
	*/
	{}
}
