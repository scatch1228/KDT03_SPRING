/*
package edu.pnu.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import org.springframework.stereotype.Repository;
@Repository
public class LogDAO {
	
	public Connection con;
	public Statement st;
	public PreparedStatement pst;
	public ResultSet rs;
	
	public LogDAO() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			String url = "jdbc:mysql://localhost:3306/bootmission";
			String id = "musthave";
			String pwd = "tiger";
			con = DriverManager.getConnection(url, id, pwd);

			System.out.println("DB connection successful (default generator)");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}//generator
	
	public void addLog(String method, String query, String success) {
		String sql = "INSERT INTO dblog (method, sqlstring, success) VALUES (?, ?, "+success+")";
		try {
			pst = con.prepareStatement(sql);
			pst.setString(1, method);
			pst.setString(2, query);
			int n = pst.executeUpdate();
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}

}
*/