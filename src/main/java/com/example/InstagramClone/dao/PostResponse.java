package com.example.InstagramClone.dao;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.InstagramClone.modal.UsersPost;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter @Setter @Component @ToString
public class PostResponse {

	private List<UsersPost> postsOfUser;
	private UsersPost singlePostOfUser;

}
