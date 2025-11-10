package com.study.es.userDocument;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

//@RestController
//@RequestMapping("users")
public class UserController {

	@Autowired
	private UserDocumentRepository userDocumentRepository;

	@PostMapping()
	public UserDocument createUser(@RequestBody UserCreateRequestDTO requestDTO) {
		UserDocument user = requestDTO.toEntity();

		return userDocumentRepository.save(user);
	}

	@GetMapping()
	public Page<UserDocument> findUsers() {
		return userDocumentRepository.findAll(PageRequest.of(0, 10));
	}

	@GetMapping("/{id}")
	public UserDocument findUserById(@PathVariable String id) {
		return userDocumentRepository.findById(id).orElseThrow(() -> new RuntimeException("user not found"));
	}

	@PutMapping("/{id}")
	public UserDocument updateUser(@PathVariable String id, @RequestBody UserUpdateRequestDTO requestDTO) {
		UserDocument existingUser = userDocumentRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("user not found"));

		existingUser.setName(requestDTO.getName());
		existingUser.setAge(requestDTO.getAge());
		existingUser.setIsActive(requestDTO.getIsActive());

		return userDocumentRepository.save(existingUser);
	}

	@DeleteMapping("/{id}")
	public void deleteUser(@PathVariable String id) {
		UserDocument user = userDocumentRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("user not found"));

		userDocumentRepository.delete(user);
	}
}
