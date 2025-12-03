package com.example.InstagramClone.constants;

import java.nio.file.attribute.UserPrincipalNotFoundException;

import org.hibernate.annotations.NotFound;

import lombok.Getter;

@Getter
public enum ErrorCode{

	Fail("Image", "400","Please provide photo within 30MB"),
	Failuser("userId","401","Please provide postId"),
	InvalidPostId("postId","400","Invalid postId"),
	InvalidCommentId("commentId","400","Invalid CommentId"),
	InvalidOrWrongUserId("userId","400","Invalid/wrongUserId"),
	NotFound("username","404", "username not found"),
	UserIdNotFound("user id","404","user id not found"),
	InvalidToken("token","404","Invalid token");
	
	private String fieldname;
	private String fieldCode;
	private String fieldDesc;
	
	private ErrorCode(String fieldname, String fieldCode, String fieldDesc) {
		this.fieldname = fieldname;
		this.fieldCode = fieldCode;
		this.fieldDesc = fieldDesc;
	} 
	
	
}
