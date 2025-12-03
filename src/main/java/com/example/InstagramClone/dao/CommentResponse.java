package com.example.InstagramClone.dao;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.InstagramClone.dto.CommentDto;
import com.example.InstagramClone.modal.Comment;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Component
@Getter @Setter @AllArgsConstructor @NoArgsConstructor
public class CommentResponse {

	String message;
	String code;
	Comment commentRes;
	List<Comment> commentsresponse;
}
