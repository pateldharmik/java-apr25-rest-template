package org.example.javaapr25resttemplate.controller;

import lombok.AllArgsConstructor;
import org.example.javaapr25resttemplate.dto.GitUser;
import org.example.javaapr25resttemplate.service.GitUserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor

@RestController
@RequestMapping("/git")
public class GitUserController {

	private final GitUserService gitUserService;

	@GetMapping("/user/{username}")
	public GitUser fetchUser(@PathVariable("username") String username) {
		return gitUserService.fetchUser(username);
	}
}
