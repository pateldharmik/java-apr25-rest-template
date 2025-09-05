package org.example.javaapr25resttemplate.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class GitUser {

	private Integer id;
	private String login;
	private String name;
	private String url;
	private String company;
	private String location;
	private String type;
	private String user_view_type;
	private String repos_url;
	private String bio;
	private String blog;
	private String node_id;
}
