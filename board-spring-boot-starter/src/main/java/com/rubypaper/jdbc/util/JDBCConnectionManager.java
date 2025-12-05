package com.rubypaper.jdbc.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class JDBCConnectionManager {
	private String driver;
	private String url;
	private String name;
	private String pass;

	public void setDriver(String driver) {
		this.driver = driver;
	}
	public void setUrl(String url) {
		this.url = url;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setPass(String pass) {
		this.pass = pass;
	}
	
	public Connection getConnection() {
		try {
			Class.forName(driver);
			return DriverManager.getConnection(url, name, pass);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	@Override
	public String toString() {
		return "JDBCConnectionManager [driver=" + driver + ", url=" + url + ", name=" + name + ", pass=" + pass + "]";
	}
	
	
}
