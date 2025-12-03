package com.example.InstagramClone.exception;

public class CommentException extends Exception{

	private String code;

	public CommentException(String message,String code) {
		super(message);
		this.code = code;
	}
	
	public String getCode() {
		return code;
	}

}
