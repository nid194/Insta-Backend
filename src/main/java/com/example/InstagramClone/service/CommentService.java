package com.example.InstagramClone.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.InstagramClone.Repository.CommentRepo;
import com.example.InstagramClone.Repository.PostRepo;
import com.example.InstagramClone.Repository.ReelRepo;
import com.example.InstagramClone.constants.ErrorCode;
import com.example.InstagramClone.dao.CommentResponse;
import com.example.InstagramClone.dao.ErrorFields;
import com.example.InstagramClone.dao.Response;
import com.example.InstagramClone.dao.UserResponse;
import com.example.InstagramClone.dto.UserDto;
import com.example.InstagramClone.exception.CommentException;
import com.example.InstagramClone.exception.ReelException;
import com.example.InstagramClone.modal.Comment;
import com.example.InstagramClone.modal.Reel;
import com.example.InstagramClone.modal.UsersPost;

@Service 
public class CommentService {
	
	@Autowired
	private UserService userService;
	
	@Autowired
	private PostService postService;
	
	@Autowired
	private PostRepo postRepo;
	
	@Autowired
	private CommentRepo commentRepo;
	
	@Autowired
	private ReelRepo reelRepo;

	
	public Response addComment(Comment comment, Long data, Integer userId)  {
		
			 Response response = new Response();
			 UsersPost usersPost = null;
			 Reel reel = null;
	   try {
		     UserResponse user = userService.findByUserId(userId);
		     
		     Response post = postService.findPostById(data);
		     
		     
		     if (post != null && post.getPostResponse() != null) {
		            // This ID belongs to a POST
		            usersPost = post.getPostResponse().getSinglePostOfUser();
		        } else {
		            // This ID belongs to a REEL
		            reel = reelRepo.findById(data)
		                           .orElseThrow(() -> new RuntimeException("Reel not found"));
		        }
		    
		     UserDto userDto = new UserDto();
		    
		     userDto.setEmail(user.getUserResponse().getEmail());
		     userDto.setName(user.getUserResponse().getName());
		     userDto.setUserId(user.getUserResponse().getUserId());
		     userDto.setUsername(user.getUserResponse().getUserName());
		     userDto.setUserImage(user.getUserResponse().getProfileImg());
		    
		     comment.setUser(userDto);
		     comment.setCreatedAt(LocalDateTime.now());
		     
//		     usersPost.setPostId(postId);
//		     
//		     comment.setPost(usersPost);
//		     
		     Comment createdComment = commentRepo.save(comment);
		     
		     if(post !=null) {
		    	 
		      usersPost.getComments().add(createdComment);
		      postRepo.save(usersPost);
		      
		     }else {
		    	 
		       reel.getComments().add(createdComment);
		       reelRepo.save(reel);
		       
		     }
		     
		     response.setStatus("success");
		     return response;
		
		}catch(Exception e) {
			e.printStackTrace();
			response.setStatus("error");
		}
		return response;
	}
	
	public CommentResponse findCommentById(Long commentId) throws CommentException{
		
		 Comment comment = commentRepo.findById(commentId).get();
		 
		 if(comment ==null) {
			 throw new CommentException("comment id not found", "400");
		 }
		 CommentResponse response = new CommentResponse();
		 
		 response.setMessage("comment found");
		 response.setCode("200");
		 response.setCommentRes(comment);
	
		return response;
	}
	
	public CommentResponse likeComment(Long commentId, Integer userId) throws CommentException{
		
		CommentResponse response = new CommentResponse();
		
		CommentResponse id = findCommentById(commentId);
		
		Comment comment = id.getCommentRes();
		
		UserResponse user = userService.findByUserId(userId);
		
		if(id == null && user == null) {
			
			throw new CommentException("no user with this id liked the comment", "400");
			
		}
		
		UserDto userDto = new UserDto();
		
		 userDto.setEmail(user.getUserResponse().getEmail());
	     userDto.setName(user.getUserResponse().getName());
	     userDto.setUserId(user.getUserResponse().getUserId());
	     userDto.setUsername(user.getUserResponse().getUserName());
	     userDto.setUserImage(user.getUserResponse().getProfileImg());
	     
	     comment.getLikedComments().add(userDto);
	     
	     commentRepo.save(comment);
	     
	     response.setCode("200");
	     response.setCommentRes(comment);
	     
		return response;
	}
	
	public CommentResponse unlikeComment(Long commentId, Integer userId) throws CommentException{
          
		CommentResponse response = new CommentResponse();
		
		CommentResponse id = findCommentById(commentId);
		
		Comment comment = id.getCommentRes();
		
		UserResponse user = userService.findByUserId(userId);
		
		 if(id == null && user == null) {
			
			throw new CommentException("no user with this id liked the comment", "400");
			
		}
		
		UserDto userDto = new UserDto();
		
		 userDto.setEmail(user.getUserResponse().getEmail());
	     userDto.setName(user.getUserResponse().getName());
	     userDto.setUserId(user.getUserResponse().getUserId());
	     userDto.setUsername(user.getUserResponse().getUserName());
	     userDto.setUserImage(user.getUserResponse().getProfileImg());
	     
	     comment.getLikedComments().remove(userDto);
	     
	     commentRepo.save(comment);
	     
	     response.setCode("200");
	     response.setMessage("Like removed");
	   
	     
		return response;
	}
	
	public CommentResponse findCommentByPostId(Long postId)throws CommentException{
		
		CommentResponse response =null;
	 try {
		  
		  List<Comment> comments = commentRepo.findCommentsByPostId(postId);
		  
		  response = new CommentResponse();
		  response.setMessage("all comments");
		  response.setCommentsresponse(comments);   
		 
		  return response;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return response;
	}
	
	public CommentResponse findReelComment(Long reelId)throws ReelException,CommentException{
		CommentResponse response =null;
		 try {
			  
			  List<Comment> comments = commentRepo.findCommentsByReelId(reelId);
			  
			  response = new CommentResponse();
			  response.setMessage("all comments");
			  response.setCommentsresponse(comments);   
			 
			  return response;
			}catch(Exception e) {
				e.printStackTrace();
			}
			return response;
		}
	public ErrorFields fillerror(ErrorCode error) {
		return new ErrorFields(error.getFieldCode(),error.getFieldname(),error.getFieldDesc());
	}
	
}
