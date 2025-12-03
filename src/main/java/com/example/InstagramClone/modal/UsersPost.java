package com.example.InstagramClone.modal;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.example.InstagramClone.dto.UserDto;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "posts")
@Getter @Setter @AllArgsConstructor @NoArgsConstructor
public class UsersPost {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long postId;
	@Column(name = "caption")
	private String caption;
	@Column(name = "img_url",length = 1000)
	private String imgUrl;
	@Column(name = "createdAt", nullable = false, updatable = true)
	private LocalDateTime createdAt;
	private String location;
	
	@Embedded
	@AttributeOverrides({
		@AttributeOverride(name = "id", column = @Column(name ="user_id")),
		@AttributeOverride(name = "email", column = @Column(name ="user_email")),
	})
	private UserDto user;
	
	@OneToMany
	private List<Comment> comments = new ArrayList<Comment>();
	
    @Embedded
    @ElementCollection
    @JoinTable(name = "likedByUser" , joinColumns = @JoinColumn(name = "liked_post_id")) 
	private Set<UserDto> likedByUser = new HashSet<>();
	
	@Override
	public String toString() {
		return "UsersPost [postId=" + postId + ", caption=" + caption + ", imgUrl=" + imgUrl + ", createdAt="
				+ createdAt + ", location=" + location + ", user=" + user + ", comments=" + comments + ", likedByUser="
				+ likedByUser + "]";
	}
	
}
