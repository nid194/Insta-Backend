package com.example.InstagramClone.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.InstagramClone.config.JwtUtils;
import com.example.InstagramClone.dao.Response;
import com.example.InstagramClone.dao.StoryResponse;
import com.example.InstagramClone.exception.StoryException;
import com.example.InstagramClone.exception.UserException;
import com.example.InstagramClone.modal.Story;
import com.example.InstagramClone.service.StoryService;

@RestController
@RequestMapping("/api/stories")
public class StoryController {
	
	@Autowired
	private StoryService storyService;
	
	@Autowired
	private JwtUtils jwtUtils;
	
	@PostMapping("/addStory")
	public ResponseEntity<StoryResponse> addStory(@RequestBody Story story, @RequestHeader("Authorization") String token)throws UserException{
		
		Integer userId = jwtUtils.getUserIdFromToken(token);
		StoryResponse response = storyService.addStory(story, userId);
		
		return new ResponseEntity<StoryResponse>(response, HttpStatus.OK);
	}
	
	@PostMapping("/findAllStoryOfUser")
	public ResponseEntity<StoryResponse> findAllStory(@RequestHeader("Authorization") String token)throws UserException,StoryException{
		
		Integer userId = jwtUtils.getUserIdFromToken(token);
		StoryResponse response = storyService.findStoryByUserId(userId);
		
		return new ResponseEntity<StoryResponse>(response, HttpStatus.OK);
	}

}
