package com.example.InstagramClone.dao;

import java.util.List;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Component
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Accessors(chain = true)
public class Response {

	private String status;
	private String message;
	private UserResponse singleuserResponse;
	private PostResponse postResponse;
	private List<ErrorFields> error;
}
