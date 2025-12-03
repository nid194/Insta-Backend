package com.example.InstagramClone.dto;

import java.util.Objects;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor @Getter @Setter @NoArgsConstructor
@Embeddable
public class UserDto {

	private Integer userId;
	private String username;
	private String email;
	private String name;
	private String userImage;
	
	@Override
	public int hashCode() {
		return Objects.hash(email, name, userId, userImage, username);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		UserDto other = (UserDto) obj;
		return Objects.equals(email, other.email) && Objects.equals(name, other.name)
				&& Objects.equals(userId, other.userId) && Objects.equals(userImage, other.userImage)
				&& Objects.equals(username, other.username);
	}
	
}
