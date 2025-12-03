package com.example.InstagramClone.dao;

import java.util.Set;
import org.springframework.stereotype.Component;
import com.example.InstagramClone.dto.UserDto;
import lombok.NoArgsConstructor;

@Component @NoArgsConstructor
public class TokenResponse {
	
	private String status;
	private String token;
	private UserDto user;
	private Set<UserDto> following;
	
	
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	public Set<UserDto> getFollowing() {
		return following;
	}
	public void setFollowing(Set<UserDto> list) {
		this.following = list;
	}
	public UserDto getUser() {
		return user;
	}
	public void setUser(UserDto user) {
		this.user = user;
	}
	
	public TokenResponse(String status, String token,UserDto user, Set<UserDto> following) {
		super();
		this.status = status;
		this.token = token;
		this.user = user;
		this.following = following;
	}
	
	@Override
	public String toString() {
		return "TokenResponse [status=" + status + ", token=" + token + ", user=" + user + ", following=" + following
				+ "]";
	}
	
}
