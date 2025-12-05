package com.rubypaper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.TestRestTemplate;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureTestRestTemplate;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.core.annotation.Order;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import com.rubypaper.BoardVO;

import tools.jackson.databind.ObjectMapper;

//@SpringBootTest(webEnvironment = WebEnvironment.MOCK)
//@AutoConfigureMockMvc
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@AutoConfigureTestRestTemplate
public class BoardControllerTest {
	/*
	@Autowired
	private MockMvc mockMvc;
	
	@Test
	public void testHello() throws Exception{
		mockMvc.perform(get("/hello").param("name","둘리"))
		.andExpect(status().isOk())
		.andExpect(content().string("hello, 둘리"))
		.andDo(print());
		
	}
	
	@Test
	public void testHelloJson() throws Exception{
		ObjectMapper objectMapper = new ObjectMapper();
		MvcResult mvcResult = mockMvc.perform(get("/getBoard").param("seq", "100"))
				.andExpect(status().isOk())
				.andExpect(content().contentType(MediaType.APPLICATION_JSON))
				.andExpect(jsonPath("$writer").value("테스터"))
				.andDo(print())
				.andReturn();
		String jsonString = mvcResult.getResponse().getContentAsString();
		BoardVO board = objectMapper.readValue(jsonString, BoardVO.class);
		assertEquals(board.getSeq(), "100");
	}*/
	
	
	@Autowired
	private TestRestTemplate restTemplate;
	
	@Test
	public void testHello() {
		String result = restTemplate.getForObject("/hello?name=Dooly", String.class);
		assertEquals("hello, Dooly", result);
	}
}
