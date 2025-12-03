package com.example.InstagramClone.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.InstagramClone.config.JwtUtils;
import com.example.InstagramClone.dao.Response;
import com.example.InstagramClone.dao.UserResponse;
import com.example.InstagramClone.exception.UserException;
import com.example.InstagramClone.modal.UserDetail;
import com.example.InstagramClone.service.UserService;
import java.util.Collections;

@RestController
public class UserController {

	@Autowired
	private UserService userService;
	
	@Autowired
	private JwtUtils jwtUtils;

	@PostMapping("/findUserById")
	public ResponseEntity<Response> findUser(@RequestParam Integer userId)
	{
		UserResponse response = new UserResponse();
		Response finalResponse = new Response();
		try {
			response = userService.findByUserId(userId);
			finalResponse.setSingleuserResponse(response);
			return new ResponseEntity<>(finalResponse, HttpStatus.OK);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new Response("Fail","",null,null, Collections.emptyList()));
		}
	}

	@PostMapping("/followUser")
	public ResponseEntity<Response> followUser(@RequestHeader("Authorization") String token, @RequestParam Integer followUserId) {
		Response response = new Response();
		try {
		    	Integer user = jwtUtils.getUserIdFromToken(token);
			    response = userService.followUser(user, followUserId);
			    return new ResponseEntity<>(response, HttpStatus.OK);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new Response("Fail","", null,null, Collections.emptyList()));
		}
	}

	@PostMapping("/unfollowUser")
	public ResponseEntity<Response> unfollowUser(@RequestHeader("Authorization") String token, @RequestParam Integer unfollowUserId) {
		Response response = new Response();
		try {
			Integer user = jwtUtils.getUserIdFromToken(token);
			response = userService.unfollowUser(user, unfollowUserId);
			return new ResponseEntity<>(response, HttpStatus.OK);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new Response("Fail","",null,null, Collections.emptyList()));
		}
	}

	@GetMapping("/findByUsername")
	public ResponseEntity<Response> findUserByUsername(@RequestParam String username) {
		Response response = new Response();
		try {
			response = userService.findByUsername(username);
//		      response.setSingleuserResponse(userResponse);
			return new ResponseEntity<>(response, HttpStatus.OK);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new Response("Fail","",null,null, Collections.emptyList()));
		}
	}

	@GetMapping("/findAllUser")
	public ResponseEntity<Response> findAllUserIds() {

		UserResponse response = new UserResponse();
		Response finalResponse = new Response();
		try {
			response = userService.findAllUser();
			finalResponse.setSingleuserResponse(response);
			return new ResponseEntity<>(finalResponse, HttpStatus.OK);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new Response("Fail","",null,null, Collections.emptyList()));
		}
	}

	@PostMapping("/searchUser")
	public ResponseEntity<UserResponse> searchUserByIdOrUsername(@RequestParam ("q")  String query)throws UserException {

		   UserResponse response = new UserResponse();
			response = userService.searchUser(query);
			return new ResponseEntity<>(response, HttpStatus.OK);
		} 
	
	@PutMapping("/profile")
	public ResponseEntity<UserResponse> findUserProfile(@RequestHeader("Authorization") String token)throws UserException{
		
		  UserResponse response = new UserResponse();

			Integer user = jwtUtils.getUserIdFromToken(token);
			response = userService.findUserProfile(user);
			return new ResponseEntity<>(response, HttpStatus.OK);
	}
	
	@PutMapping("/account/editProfile")
	public ResponseEntity<Response> updatedUserDetail(@RequestHeader("Authorization") String token,@RequestBody UserDetail reqUser){
		
     Response response = new Response();
		
		try {
			 Integer userId = jwtUtils.getUserIdFromToken(token);
			 UserDetail user =  userService.findUserProfile(userId).getUserResponse();
			 response = userService.updateUserDetails(reqUser, user);
			 return new ResponseEntity<>(response, HttpStatus.OK);
			
		}catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new Response("Fail","",null,null, Collections.emptyList()));
		}
	}

}
