package org.example.javaapr25resttemplate.service;

import lombok.AllArgsConstructor;
import org.example.javaapr25resttemplate.dto.GitUser;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@AllArgsConstructor

@Service
public class GitUserService {

	private final RestTemplate restTemplate;

	public GitUser fetchUser(String username) {
		GitUser gitUser = restTemplate.getForObject("https://api.github.com/users/" + username, GitUser.class);
		return gitUser;
	}
}
