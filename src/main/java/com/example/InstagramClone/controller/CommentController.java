package com.example.InstagramClone.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.InstagramClone.config.JwtUtils;
import com.example.InstagramClone.dao.CommentResponse;
import com.example.InstagramClone.dao.Response;
import com.example.InstagramClone.exception.CommentException;
import com.example.InstagramClone.exception.ReelException;
import com.example.InstagramClone.modal.Comment;
import com.example.InstagramClone.service.CommentService;

@RestController
@RequestMapping("/api/comment")
public class CommentController {

	@Autowired
	private CommentService commentService;
	
	@Autowired
	private JwtUtils jwtUtils;
	
	@PostMapping("/addComment")
	public ResponseEntity<Response> createComment(@RequestBody Comment comment,@RequestParam Long data,@RequestHeader("Authorization") String token)throws CommentException{
		
		
		Integer user = jwtUtils.getUserIdFromToken(token);
    	Response userscomment = commentService.addComment(comment,data,user);
	
		return new ResponseEntity<>(userscomment, HttpStatus.OK);
		
	}
	
//	@GetMapping("/findCommentId")
//	public ResponseEntity<CommentResponse> findByCommentId(@RequestParam Long commentId){
//		try 
//		{
//			CommentResponse findCommentId = commentService.findCommentById(commentId);
//		
//		    return ResponseEntity.status(HttpStatus.OK).body(findCommentId);
//		  
//		}catch(Exception e) {
//			
//			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CommentResponse("comment id not found","400",null));
//		}
//	}
	
	@GetMapping("/postComments")
	public ResponseEntity<CommentResponse> findAllCommentByPostId(@RequestHeader("Authorization") String token, @RequestParam Long postId)throws CommentException{
		
		Integer user = jwtUtils.getUserIdFromToken(token);
		CommentResponse response = commentService.findCommentByPostId(postId);
		
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
	
	@GetMapping("/reelComments")
	public ResponseEntity<CommentResponse> findCommentsByReelId(@RequestHeader("Authorization") String token, @RequestParam Long reelId)throws CommentException, ReelException{
		
		Integer reelUser = jwtUtils.getUserIdFromToken(token);
		CommentResponse response = commentService.findReelComment(reelId);
		
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
	
	@PostMapping("/likeComment")
	public ResponseEntity<CommentResponse> likeComment(@RequestParam Long commentId, @RequestHeader("Authorization") String token)throws CommentException{
		
		
		Integer user = jwtUtils.getUserIdFromToken(token);
    	CommentResponse usersComment = commentService.likeComment(commentId, user);
	
		return new ResponseEntity<>(usersComment, HttpStatus.OK);
		
	}
	
	@PostMapping("/unlikeComment")
	public ResponseEntity<CommentResponse> unlikeComment(@RequestParam Long commentId, @RequestHeader("Authorization") String token)throws CommentException{
		
		
		Integer user = jwtUtils.getUserIdFromToken(token);
    	CommentResponse usersComment = commentService.unlikeComment(commentId, user);
	
		return new ResponseEntity<>(usersComment, HttpStatus.OK);
		
	}
}
