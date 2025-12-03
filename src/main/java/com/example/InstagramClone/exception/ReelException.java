package com.example.InstagramClone.exception;

public class ReelException extends Exception{

private final String code ;
	
	public ReelException(String message,String code) {
		super(message);
		this.code = code;
	}
	public String getCode() {
		return code;
	}
}
