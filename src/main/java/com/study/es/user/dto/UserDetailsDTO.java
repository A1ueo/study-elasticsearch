package com.study.es.user.dto;

import com.study.es.user.User;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class UserDetailsDTO implements UserDetails {

	private String username;
	private String password;
	private String role;

	private boolean accountNonExpired;
	private boolean accountNonLocked;
	private boolean credentialsNonExpired;
	private boolean enabled;

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		Collection<GrantedAuthority> collection = new ArrayList<>();

		collection.add(new GrantedAuthority() {
			@Override
			public String getAuthority() {
				return getRole();
			}
		});

		return collection;
	}

	public static UserDetailsDTO of(User user) {
		return UserDetailsDTO.builder()
				.username(user.getUsername())
				.password(user.getPassword())
				.role(user.getRole())

				.accountNonExpired(user.getAccountNonLocked())
				.accountNonLocked(user.getAccountNonLocked())
				.credentialsNonExpired(user.getCredentialsNonExpired())
				.enabled(user.getEnabled())

				.build();
	}
}
