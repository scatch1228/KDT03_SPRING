package edu.pnu.domain;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MemberDTO {
	private Integer id;
	private String pass;
	private String name;
	@Builder.Default
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date regidate = new Date();
}
