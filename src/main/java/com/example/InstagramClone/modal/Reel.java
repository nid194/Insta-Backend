package com.example.InstagramClone.modal;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.hibernate.annotations.CreationTimestamp;

import com.example.InstagramClone.dto.UserDto;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity @AllArgsConstructor @NoArgsConstructor @Getter @Setter
@Table(name = "reels")
public class Reel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long reelId;

    private String videoUrl;
    private String caption;
    private String location;
    
    @Embedded
	@AttributeOverride(name = "id", column = @Column(name ="user_id"))
	private UserDto user;

    @Column(name = "created_at", nullable = false, updatable = true)
    private LocalDateTime createdAt;
    
    @OneToMany
	private List<Comment> comments = new ArrayList<Comment>();
	
    @Embedded
    @ElementCollection
    @JoinTable(name = "userLikedReel" , joinColumns = @JoinColumn(name = "user_reel_id")) 
	private Set<UserDto> userLikedReel = new HashSet<>();
}
