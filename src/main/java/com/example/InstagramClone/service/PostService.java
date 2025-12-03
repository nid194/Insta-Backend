package com.example.InstagramClone.service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.hibernate.query.sqm.LiteralNumberFormatException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.example.InstagramClone.Repository.DetailRepo;
import com.example.InstagramClone.Repository.PostRepo;
import com.example.InstagramClone.constants.ErrorCode;
import com.example.InstagramClone.dao.ErrorFields;
import com.example.InstagramClone.dao.PostResponse;
import com.example.InstagramClone.dao.Response;
import com.example.InstagramClone.dao.UserResponse;
import com.example.InstagramClone.dto.PostDto;
import com.example.InstagramClone.dto.UserDto;
import com.example.InstagramClone.exception.PostException;
import com.example.InstagramClone.exception.UserException;
import com.example.InstagramClone.modal.UserDetail;
import com.example.InstagramClone.modal.UsersPost;

import io.jsonwebtoken.io.IOException;
import lombok.extern.slf4j.Slf4j;

@Service@Slf4j
public class PostService {
	
	@Autowired
	private DetailRepo repo;
	
	@Autowired
	private PostRepo postRepo;
	
	@Autowired
	private UserService userService;

	public Response createPost(UsersPost post, Integer userId)throws IOException{
		
		System.out.println("------------------service----------------");
		Response response = new Response();
		
		PostResponse postResponse = new PostResponse();
		
	     UserDetail user = userService.findByUserId(userId).getUserResponse();
	     
	     System.out.println("-------"+user);
		if(user!= null) {
			
			UserDto userDto = new UserDto();
			 userDto.setEmail(user.getEmail());
			 userDto.setName(user.getName());
			 userDto.setUserId(user.getUserId());
			 userDto.setUserImage(user.getProfileImg());
			 userDto.setUsername(user.getUserName());
		  
             post.setUser(userDto);

             post.setCreatedAt(LocalDateTime.now()); 
             
             UsersPost savingpost= postRepo.save(post);
             System.out.println("saved post:"+savingpost);
          
             postResponse.setSinglePostOfUser(savingpost);
             
             System.out.println("-----------------in service-----------------"+postResponse);
             
             response.setStatus("success");
             response.setPostResponse(postResponse);
//             System.out.println("------------------response-----------"+response);
         
		}else {
			List<ErrorFields> postError  = new ArrayList<>();
		    postError.add(fillerror(ErrorCode.Fail));
		    
		    response.setStatus("fail");
		    response.setError(postError);
		 }
		 return response;
	}

	
	public Response deletePost(Long postId, Integer userId)throws UserException,PostException {
		
		Response response = new Response();
		
         UsersPost post = postRepo.findById(postId).get();
		 UserDetail user = repo.findById(userId).get();
		 
		 if(post.getUser().getUserId().equals(user.getUserId())) {
			 postRepo.deleteById(post.getPostId());
			 response.setStatus("Deleted post");
		 }else {
			 
			 throw new PostException("post not found", "404");
		 }
		return response;
	}
	
	public Response findPostByUserId(Integer userId) throws UserException,PostException{
		
		PostResponse postResponse = null;
		Response response = new Response();
		
		if (userId == null) {
	        response.setStatus("fail");
	        response.setPostResponse(null);
	        response.setError(List.of(fillerror(ErrorCode.UserIdNotFound)));
	        return response;
	    }
				
		List<UsersPost> posts = postRepo.findByUser_UserId(userId);
		
		if(posts.size() == 0) {
			throw new UserException("this user does not have any post", "404");
		} else {
			postResponse = new PostResponse();
	        postResponse.setPostsOfUser(posts);
	        response.setStatus("success");
	        response.setPostResponse(postResponse);
	    }
		return response;
	}
	
	public Response findPostById(Long postId)throws PostException
	{
		Response response = new Response();
		PostResponse postResponse = null;
		UsersPost singlePost = postRepo.findById(postId).get();
		if(singlePost == null) {
			throw new PostException("No post found", "404");
		}else {
			postResponse = new PostResponse();
			postResponse.setSinglePostOfUser(singlePost);
		}
		
		response.setStatus("success");
		response.setPostResponse(postResponse);
		
	   return response;
	}
	
	public PostResponse findAllPostsByUserId(List<Integer> userIds)throws PostException,UserException{
		PostResponse postResponse = null;
		
		 System.out.println("------------------in service--------------");
		 
		 
		List<UsersPost> allPosts = postRepo.findAllPostsByUserIds(userIds);
		
		System.out.println("----------------"+allPosts);
		
		if(allPosts.size() == 0) {
			throw new PostException("No posts", "404");
		}else {
			postResponse = new PostResponse();
			postResponse.setPostsOfUser(allPosts);
		}
		
	   return postResponse;
	}
	
	public UserResponse savedPost(Long postId, Integer userId)throws UserException, PostException{
		
		System.out.println("-----------------------inside saved post method-----------------");
		
		UserResponse response = new UserResponse();
		
		UsersPost post = postRepo.findById(postId).get();
		
		UserDetail user = repo.findById(userId).get();
		
		if(!user.getSavedPost().contains(post)) {
			user.getSavedPost().add(post);
			repo.save(user);

		}
		response.setMessage("saved post");
		response.setUserResponse(user);
		return response;
	}
	
	public Response unsavedPost(Long postId, Integer userId)throws PostException,UserException{
		
        Response response = new Response();
		
		UsersPost post = postRepo.findById(postId).get();
		UserDetail user = userService.findByUserId(userId).getUserResponse();
		
		System.out.println("-----------------"+user);
		if(user.getSavedPost().contains(post)) {
			user.getSavedPost().remove(post);
			repo.save(user);
		}
		response.setStatus("post removed");
		return response;
	}
	
	public Response likedPost(Long postId, Integer userId)throws PostException,UserException{
		
		 Response response = new Response();
		 PostResponse postResponse = new PostResponse();
		 
         UsersPost post = postRepo.findById(postId).get();
		 UserDetail user = userService.findByUserId(userId).getUserResponse();
		 
		 UserDto userDto = new UserDto();
		 userDto.setEmail(user.getEmail());
		 userDto.setName(user.getName());
		 userDto.setUserId(user.getUserId());
		 userDto.setUserImage(user.getProfileImg());
		 userDto.setUsername(user.getUserName());
		 
		 if (!post.getLikedByUser().contains(userDto)) {
			    post.getLikedByUser().add(userDto);
			    postRepo.save(post);
			}
		postResponse.setSinglePostOfUser(post);
			
		response.setStatus("success");
		response.setPostResponse(postResponse);
		
		return response;
	}
	
	public Response unlikedPost(Long postId, Integer userId)throws PostException,UserException{
		Response response = new Response();
		 PostResponse postResponse = new PostResponse();
		 
         UsersPost post = postRepo.findById(postId).get();
		 UserDetail user = userService.findByUserId(userId).getUserResponse();
		 
		 UserDto userDto = new UserDto();
		 userDto.setEmail(user.getEmail());
		 userDto.setName(user.getName());
		 userDto.setUserId(user.getUserId());
		 userDto.setUserImage(user.getProfileImg());
		 userDto.setUsername(user.getUserName());
		 
		post.getLikedByUser().remove(userDto);
		postRepo.save(post);
		postResponse.setSinglePostOfUser(post);
			
		response.setStatus("success");
		response.setPostResponse(postResponse);
		
		return response;
	}
	
	public PostResponse findPostOfAllUser()throws PostException {
		
		PostResponse postResponse = null;
		List<UsersPost> allPost = postRepo.findAll();
		if(allPost == null) {
			throw new PostException("404", "no post by any user");
		}
		else {
			postResponse = new PostResponse();
			postResponse.setPostsOfUser(allPost);
		}
		return postResponse;
	}
	
	public ErrorFields fillerror(ErrorCode error) {
		return new ErrorFields(error.getFieldname(),error.getFieldCode(),error.getFieldDesc());
	}
}
