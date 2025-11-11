package com.study.es.user;

import com.study.es.user.dto.JoinDTO;
import com.study.es.user.dto.UserDetailsDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserService implements UserDetailsService {

	@Autowired
	private UserRepository userRepository;
	@Autowired
	private PasswordEncoder passwordEncoder;


	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		User user = userRepository.findByUsername(username).orElseThrow();
		if (user == null) {
			return null;
		}

		return UserDetailsDTO.of(user);
	}

	public void join(JoinDTO joinDTO) {
		Boolean isExist = userRepository.existsByUsername(joinDTO.getUsername());

		if (isExist) {
			return;
		}

		User user = new User();

		user.setUsername(joinDTO.getUsername());
		user.setPassword(passwordEncoder.encode(joinDTO.getPassword()));
		user.setRole("ROLE_ADMIN");

		userRepository.save(user);
	}
}
