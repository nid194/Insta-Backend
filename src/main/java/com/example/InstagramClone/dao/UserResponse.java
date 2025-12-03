package com.example.InstagramClone.dao;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import com.example.InstagramClone.dto.UserDto;
import com.example.InstagramClone.modal.UserDetail;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Component
@Getter
@Setter
@ToString
public class UserResponse {

	private String message;
	private String code;
	private UserDetail userResponse;
	private List<UserDetail> usersResponse;
//	private UserDto userFollower;
//	HttpStatus status;
}
