package com.example.InstagramClone.dao;

import java.util.List;

import javax.security.auth.Destroyable;

import org.springframework.stereotype.Component;

import com.example.InstagramClone.modal.Story;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Component @Getter @Setter @AllArgsConstructor @NoArgsConstructor
public class StoryResponse {

	private List<Story> stories;
	private Story singleStory;
	private String code;
	private String message;
}
