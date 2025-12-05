package com.rubypaper.jdbc.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix="board.jdbc")
public class JDBCConnectionManagerProperties {
	private String driver;
	private String url;
	private String name;
	private String pass;

	public String getDriver() {
		return driver;
	}
	public String getUrl() {
		return url;
	}
	public String getName() {
		return name;
	}
	public String getPass() {
		return pass;
	}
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
}
