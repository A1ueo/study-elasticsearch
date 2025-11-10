package com.study.es.user.dto;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class JoinDTO {

	private String username;
	private String password;
}
