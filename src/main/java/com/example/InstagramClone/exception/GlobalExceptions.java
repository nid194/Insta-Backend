package com.example.InstagramClone.exception;

import java.time.LocalDate;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import com.example.InstagramClone.dao.ErrorFields;

@ControllerAdvice
public class GlobalExceptions {

	@ExceptionHandler(UserException.class)
	public ResponseEntity<ErrorFields> userExceptionHandler(UserException userEx, WebRequest req){
		
		ErrorFields errors = new ErrorFields(userEx.getMessage(), req.getDescription(false), userEx.getCode());
		
		return new ResponseEntity<ErrorFields>(errors,HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorFields> otherExceptionHandler(Exception userEx, WebRequest req){
		
		ErrorFields errors = new ErrorFields(userEx.getMessage(), req.getDescription(false),null);
		
		return new ResponseEntity<ErrorFields>(errors,HttpStatus.BAD_REQUEST);
	} 
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErrorFields> MethodArgumentNotValidExceptionHandler(MethodArgumentNotValidException methodEx, WebRequest req){
		
		ErrorFields errors = new ErrorFields(methodEx.getBindingResult().getFieldError().getDefaultMessage(), "validation error",null);
		
		return new ResponseEntity<ErrorFields>(errors,HttpStatus.BAD_REQUEST);
	}
	

	@ExceptionHandler(PostException.class)
	public ResponseEntity<ErrorFields> PostExceptionHandler(PostException postEx, WebRequest req){
		
		ErrorFields errors = new ErrorFields(postEx.getMessage(), req.getDescription(false), postEx.getCode());
		
		return new ResponseEntity<ErrorFields>(errors,HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(CommentException.class)
	public ResponseEntity<ErrorFields> CommentExceptionHandler(CommentException commentEx, WebRequest req){
		
		ErrorFields errors = new ErrorFields(commentEx.getMessage(), req.getDescription(false), commentEx.getCode());
		
		return new ResponseEntity<ErrorFields>(errors,HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(StoryException.class)
	public ResponseEntity<ErrorFields> StoryExceptionHandler(StoryException StoryEx, WebRequest req){
		
		ErrorFields errors = new ErrorFields(StoryEx.getMessage(), req.getDescription(false), StoryEx.getCode());
		
		return new ResponseEntity<ErrorFields>(errors,HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(ReelException.class)
	public ResponseEntity<ErrorFields> ReelExceptionHandler(ReelException reelEx, WebRequest req){
		
		ErrorFields errors = new ErrorFields(reelEx.getMessage(), req.getDescription(false), reelEx.getCode());
		
		return new ResponseEntity<ErrorFields>(errors,HttpStatus.BAD_REQUEST);
	}
}
