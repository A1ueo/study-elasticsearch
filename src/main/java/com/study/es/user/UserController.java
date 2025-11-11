package com.study.es.user;

import com.study.es.user.dto.JoinDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	private UserService userService;

	@PostMapping("/join")
	public String join(JoinDTO joinDTO) {
		userService.join(joinDTO);
		return "ok";
	}

	@GetMapping("/admin")
	public String admin(Authentication authentication) {
		String username = authentication.getName();
		var it = authentication.getAuthorities().iterator();
		String role = it.next().getAuthority();

		return "ok " + username + " " + role;
	}
}
