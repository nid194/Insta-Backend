package com.example.InstagramClone.modal;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import com.example.InstagramClone.dto.UserDto;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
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
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "comments")
@NoArgsConstructor @Getter @Setter @AllArgsConstructor @ToString
public class Comment {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "comment_id")
    private Long commentId;

    @Column(nullable = false, length = 1000)
    private String text;

    @Column(name = "created_at",nullable = false, updatable = true)
    private LocalDateTime createdAt;
    
    @Embedded
	@AttributeOverrides({
		@AttributeOverride(name = "id", column = @Column(name ="commented_by_id")),
		@AttributeOverride(name = "email", column = @Column(name ="commented_by_email"))
	})
    private UserDto user;
    
//    @ManyToOne
//    @JoinColumn(name = "post_id") // foreign key in comments table
//    private UsersPost post;

    @Embedded
    @ElementCollection
    private Set<UserDto> likedComments = new HashSet<>();
    
    @PrePersist
    void onCreate() {               
        createdAt = LocalDateTime.now();
    }
	
}
