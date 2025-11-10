package com.study.es.user;

import com.study.es.user.dto.JoinDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/user")
public class UserController {

	@Autowired
	private UserService userService;

	@PostMapping("/join")
	@ResponseBody
	public String join(JoinDTO joinDTO) {
		userService.join(joinDTO);
		return "ok";
	}
}
