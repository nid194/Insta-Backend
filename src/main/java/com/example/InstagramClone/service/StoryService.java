package com.example.InstagramClone.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.InstagramClone.Repository.StoryRepo;
import com.example.InstagramClone.dao.StoryResponse;
import com.example.InstagramClone.dao.UserResponse;
import com.example.InstagramClone.dto.UserDto;
import com.example.InstagramClone.exception.StoryException;
import com.example.InstagramClone.exception.UserException;
import com.example.InstagramClone.modal.Story;
import com.example.InstagramClone.modal.UserDetail;

@Service
public class StoryService {
	
	@Autowired
	private StoryRepo storyRepo;
	
	@Autowired
	private UserService userService;

	public StoryResponse addStory(Story story, Integer userId)throws UserException{
		
		StoryResponse response = null;
		
	    	UserResponse userResponse = userService.findByUserId(userId);
	    	
	    	if(userResponse ==null) {
	    		
	    		throw new UserException(null, null);
	    	}else {
		
		        UserDetail user = userResponse.getUserResponse();
		 
//		        UserDto userDto = new UserDto();
//		
//		        userDto.setEmail(user.getEmail());
//	            userDto.setName(user.getName());
//	            userDto.setUserId(user.getUserId());
//	            userDto.setUsername(user.getUserName());
//	            userDto.setUserImage(user.getProfileImg());
	     
	            story.setUser(user);
	            
	            story.setCreatedAt(LocalDateTime.now());
	            
	            user.getStory().add(story);
	     
	             Story newStory =  storyRepo.save(story);
	            
	            response = new StoryResponse();
	            response.setCode("200");
	 	        response.setMessage("story added");
	 	        response.setSingleStory(newStory);
	       }
     
		return response;
	}
	
	public StoryResponse findStoryByUserId(Integer userId)throws UserException,StoryException{
		
		StoryResponse storyResponse =null;
		UserResponse user = userService.findByUserId(userId);
		
		if(user == null) {
			throw new UserException("user not found", "400");
		}
		
		List<Story> stories = user.getUserResponse().getStory();
		if(stories == null || stories.size()==0) {
    		
    		 throw new StoryException("no story added by user", "400");
    	}else {
    		
    		storyResponse = new StoryResponse();
    		storyResponse.setCode("200");
    		storyResponse.setMessage("this are the stories added by the user");
    		storyResponse.setStories(stories);
    	}
		
		return storyResponse;
	}
	
	
	
}
