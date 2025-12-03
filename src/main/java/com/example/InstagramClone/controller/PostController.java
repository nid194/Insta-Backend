package com.example.InstagramClone.controller;

import java.util.Collections;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.InstagramClone.config.JwtUtils;
import com.example.InstagramClone.dao.ErrorFields;
import com.example.InstagramClone.dao.PostResponse;
import com.example.InstagramClone.dao.Response;
import com.example.InstagramClone.dao.UserResponse;
import com.example.InstagramClone.exception.PostException;
import com.example.InstagramClone.exception.UserException;
import com.example.InstagramClone.modal.UserDetail;
import com.example.InstagramClone.modal.UsersPost;
import com.example.InstagramClone.service.PostService;
import com.example.InstagramClone.service.UserService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/posts")@Slf4j
public class PostController {
	
	@Autowired
	private PostService postService;
	
	@Autowired
	private UserService userService;
	
	@Autowired
	private JwtUtils jwtUtils;

	@PostMapping("/create")
	public ResponseEntity<Response> createPost(@RequestBody UsersPost post,@RequestHeader("Authorization") String token){
	 try {
		     Integer user = jwtUtils.getUserIdFromToken(token); 
	    	 Response createdPost = postService.createPost(post, user);
		
		    log.info("--------------------------------------"+createdPost);
		
		   return ResponseEntity.ok(createdPost);
	  }catch(Exception e){
		  return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new Response("","",null,null,Collections.emptyList()));
	}
	}
	
	@GetMapping("/allPostByUserId")
	public ResponseEntity<Response> findPostByUserId(@RequestParam Integer userId){
		 try {
   	          
	           Response post = postService.findPostByUserId(userId);
	           
	           return ResponseEntity.ok(post);
	        
        }catch (UserException e) {
            // Custom handling for user errors
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new Response("fail"," post with this user id not found", null, null,
                            List.of(new ErrorFields("userId", "404", e.getMessage()))));

        } catch (Exception e) {
            e.printStackTrace(); // Always log unexpected exceptions
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new Response("fail","", null, null, Collections.emptyList()));
        }
	}
	
	@DeleteMapping("/delete")
	public ResponseEntity<Response> deletePost(@RequestParam Long postId,@RequestHeader("Authorization") String token){
		 try {
   	      
			   Integer user = jwtUtils.getUserIdFromToken(token); 
	       
	           postService.deletePost(postId, user);
	           
	           return new ResponseEntity<>(HttpStatus.ACCEPTED);
	        
        }catch (UserException e) {
            // Custom handling for user errors
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new Response("fail","post id not found", null, null,
                            List.of(new ErrorFields("postId", "404", e.getMessage()))));

        } catch (Exception e) {
            e.printStackTrace(); // Always log unexpected exceptions
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new Response("fail","Something went wrong",null, null, Collections.emptyList()));
        }
	}
	
	@GetMapping("/findById")
	public ResponseEntity<Response> findPostById(@RequestParam Long postId){
		 try {
   	      
	           Response post = postService.findPostById(postId);
	           
	           return ResponseEntity.ok(post);
	        
        }catch(Exception e){
	       return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new Response("fail","",null,null,Collections.emptyList()));
	  }
	}
	
	@GetMapping("/following")
	public ResponseEntity<PostResponse> findAllUserPosts(@RequestParam List<Integer> userIds)throws UserException,PostException{
	   	      
	           PostResponse listOfPosts= postService.findAllPostsByUserId(userIds);
	           return ResponseEntity.ok(listOfPosts);
	}
	
	@PutMapping("/savePost")
	public ResponseEntity<UserResponse> savedPostOfUser(@RequestParam Long postId, @RequestHeader("Authorization") String token)throws UserException,PostException
	{
			   Integer user = jwtUtils.getUserIdFromToken(token);
	           UserResponse savedPostofUser= postService.savedPost(postId, user);
	           return new ResponseEntity<>(savedPostofUser,HttpStatus.OK);
	        
        
	}
	
	@PutMapping("/unsavePost")
	public ResponseEntity<Response> unsavedPostOfUser(@RequestParam Long postId,@RequestHeader("Authorization") String token){
		try {
	   	      
			   Integer user = jwtUtils.getUserIdFromToken(token);
	           Response unsavedPostofUser= postService.unsavedPost(postId, user);
	           return new ResponseEntity<>(unsavedPostofUser,HttpStatus.OK);
	        
        }catch(Exception e){
	          return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new Response("fail","",null,null,Collections.emptyList()));
	  }
	}
	
	@PostMapping("/likePost")
	public ResponseEntity<Response> likedPostOfUser(@RequestParam Long postId,@RequestHeader("Authorization") String token){
		try {
			   Integer user = jwtUtils.getUserIdFromToken(token);
	           Response likedPostofUser= postService.likedPost(postId, user);
	           
	           return ResponseEntity.ok(likedPostofUser);
	           
	        
        }catch(Exception e){
	          return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new Response("","",null,null,Collections.emptyList()));
	  }
	}
	
	@PostMapping("/unlikePost")
	public ResponseEntity<Response> unlikedPostOfUser(@RequestParam Long postId,@RequestHeader("Authorization") String token){
		try {
			
			   Integer user = jwtUtils.getUserIdFromToken(token);
	           Response unlikedPostofUser= postService.unlikedPost(postId, user);
	           
	           return new ResponseEntity<>(unlikedPostofUser,HttpStatus.OK);
	        
        }catch(Exception e){
	          return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new Response("","",null,null,Collections.emptyList()));
	  }
	}
	
	@GetMapping("/allUserPost")
	public ResponseEntity<PostResponse> findPostOfAllUser(@RequestHeader("Authorization") String token)throws PostException{
		
		PostResponse postResponse = new PostResponse();
		 postResponse = postService.findPostOfAllUser();
		 return new ResponseEntity<>(postResponse,HttpStatus.OK);
	}
}
