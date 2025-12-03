package com.example.InstagramClone.modal;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "stories")
@Getter @Setter @AllArgsConstructor @NoArgsConstructor @ToString
public class Story {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "story_id")
	private Integer storyId;
	
	
	@ManyToOne
	@JoinColumn(name = "user_id")
	private UserDetail user;
	
	@NonNull
	private String img;
	
	private String caption;
	
	private LocalDateTime createdAt;
	
}
