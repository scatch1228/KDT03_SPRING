package com.rubypaper;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.env.Environment;

@SpringBootTest(properties={"author.nation=Korea"})
public class PropertiesTest {
	@Autowired
	Environment environment;
	
	@Test
	public void testMethod() {
		System.out.println("name : " + environment.getProperty("author.name"));
		System.out.println("age : " + environment.getProperty("author.age"));
		System.out.println("nation : " + environment.getProperty("author.nation"));		
	}
}
