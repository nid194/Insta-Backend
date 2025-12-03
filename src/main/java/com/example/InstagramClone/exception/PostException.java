package com.example.InstagramClone.exception;

public class PostException extends Exception{

	private final String code ;
	
	public PostException(String message,String code) {
		super(message);
		this.code = code;
	}
	public String getCode() {
		return code;
	}

}
