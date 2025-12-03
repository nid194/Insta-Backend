package com.example.InstagramClone.exception;

public class StoryException extends Exception{

	private String code;

	public StoryException(String message,String code) {
		super(message);
		this.code = code;
	}
	
	public String getCode() {
		return code;
	}

}
