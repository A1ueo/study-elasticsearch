package com.study.es.userDocument;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class UserCreateRequestDTO {

	private String id;
	private String name;
	private Long age;
	private Boolean isActive;

	public UserDocument toEntity() {
		return UserDocument.builder()
				.id(id)
				.name(name)
				.age(age)
				.isActive(isActive)
				.build();
	}
}
