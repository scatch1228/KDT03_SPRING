package com.rubypaper;

import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

import com.rubypaper.domain.Board;

public class JPAClient {
	public static void main(String[] args) {
		/*
	  //글쓰기
		// EntityManagerFactory생성
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("Ch04");
		
		// EntityManager생성
		EntityManager em = emf.createEntityManager();
		
		// Transaction 생성
		EntityTransaction tx = em.getTransaction();
		
		try {
			// Transaction start
			tx.begin();
			
			// DB에저장할객체생성
			Board board = new Board();
			board.setTitle("남이섬 강촌 낭만열차");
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
	*/
	
	
	//검색하기1
	/*
		// EntityManagerFactory생성
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("Ch04");
		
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
	*/
	
	/*
	//검색하기2
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("Ch04");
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
	*/

	/*
	//엔티티 수정
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("Ch04");
		EntityManager em = emf.createEntityManager();
		
		EntityTransaction tx = em.getTransaction();
		try {
			tx.begin();
			
			Board board = em.find(Board.class, 1L);
			board.setTitle("검색한 게시글의 제목 수정?!");
			
			tx.commit();
		} catch(Exception e) {
			e.printStackTrace();
			tx.rollback();
		} finally {
			em.close();
			emf.close();
		}
	*/
	
	/*
		//삭제
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("Ch04");
		EntityManager em = emf.createEntityManager();
		
		EntityTransaction tx = em.getTransaction();
		try {
			tx.begin();
			
			Board board = em.find(Board.class, 1L);
			em.remove(board);
			
			tx.commit();
		} catch(Exception e) {
			e.printStackTrace();
			tx.rollback();
		} finally {
			em.close();
			emf.close();
		}
		*/
		/*
		//목록검색과 JPQL1
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("Ch04");
		EntityManager em = emf.createEntityManager();
		
		EntityTransaction tx = em.getTransaction();
		try {
			tx.begin();
			
			 Board board = new Board();
			 board.setTitle("헤돈");
			 board.setWriter("1층 관리자");
			 board.setContent("밤소년");
			 board.setCreateDate(new Date());
			 board.setCnt(0L);
			 em.persist(board);
			
			tx.commit();
			
			String jqpl="SELECT b FROM Board b ORDER BY b.seq DESC";
			TypedQuery<Board> query = em.createQuery(jqpl, Board.class);
			List<Board> boardList = query.getResultList();
			for(Board b : boardList)
				System.out.println("----> " + b.toString());
			
		} catch(Exception e) {
			e.printStackTrace();
			tx.rollback();
		} finally {
			em.close();
			emf.close();
		}
		*/
		
		//목록검색과 JPQL2
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("Ch04");
		EntityManager em = emf.createEntityManager();
		
		EntityTransaction tx = em.getTransaction();
		try {
			tx.begin();
			
			 Board board = new Board();
			 board.setTitle("속리산 단풍 + 모노레일 탑승 목탁봉 전망대");
			 board.setWriter("월드 여행사");
			 board.setContent("특별한 추억을 선사할 속리산 단풍여행!");
			 board.setCreateDate(new Date());
			 board.setCnt(0L);
			 em.persist(board);
			
			tx.commit();
			
			String jqpl="SELECT b.seq, b.title FROM Board b ORDER BY b.seq DESC";
			Query query = em.createQuery(jqpl);
			List<Object[]> resList = query.getResultList();
			for(Object[] b : resList) {
				System.out.print(b[0]);
				if(1<b.length)
					for(int i=0; i<b.length; i++)
						System.out.print(", "+b[i]);
				System.out.println();
			}
			
		} catch(Exception e) {
			e.printStackTrace();
			tx.rollback();
		} finally {
			em.close();
			emf.close();
		}
	}
}
