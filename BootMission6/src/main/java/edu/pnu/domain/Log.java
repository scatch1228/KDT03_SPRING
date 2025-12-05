package edu.pnu.domain;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
public class Log {
	@Id
	private Integer id;
	@Column(name = "MEMBER_ID")
	private String method;
	private String sqlstring;
	@Builder.Default
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date regidate = new Date();
	private boolean success;
}
