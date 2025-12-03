package com.example.InstagramClone.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authorization.method.ThrowingMethodAuthorizationDeniedHandler;
import org.springframework.stereotype.Service;

import com.example.InstagramClone.Repository.DetailRepo;
import com.example.InstagramClone.Repository.ReelRepo;
import com.example.InstagramClone.dao.PostResponse;
import com.example.InstagramClone.dao.ReelResponse;
import com.example.InstagramClone.dao.Response;
import com.example.InstagramClone.dao.UserResponse;
import com.example.InstagramClone.dto.UserDto;
import com.example.InstagramClone.exception.PostException;
import com.example.InstagramClone.exception.ReelException;
import com.example.InstagramClone.exception.UserException;
import com.example.InstagramClone.modal.Reel;
import com.example.InstagramClone.modal.UserDetail;
import com.example.InstagramClone.modal.UsersPost;

@Service
public class ReelService {
	
	@Autowired
	private UserService userService;
	
	@Autowired
	private ReelRepo reelRepo;
	
	@Autowired
	private DetailRepo userRepo;

      public ReelResponse createReel(Reel reel, int userId)throws ReelException {
    	  ReelResponse response = null;
    	  UserDetail user = userService.findByUserId(userId).getUserResponse();
    	  if(user!=null) {
    		  UserDto userDto = new UserDto();
    		  userDto.setUserId(user.getUserId());
    		  userDto.setUsername(user.getUserName());
    		  userDto.setEmail(user.getEmail());
    		  userDto.setName(user.getName());
    		  
    		  reel.setUser(userDto);
    		  reel.setCreatedAt(LocalDateTime.now());
    		  
    		  Reel savedReel =reelRepo.save(reel);
    		  
    		  response = new ReelResponse();
    		  response.setCode("200");
    		  response.setMessage(" reel added");
    		  response.setSingleReel(savedReel);
    	  }else {
    		  throw new ReelException("no reel found with this user id", "400");
    	  }
    	  return response;
      }
      
      public ReelResponse getReels()throws ReelException {
    	  ReelResponse response = null;
    	  List<Reel> reel = reelRepo.findReelsByOrderByCreatedAtDesc();
    		 if(reel !=null) {
    		  response = new ReelResponse();
    		  response.setCode("200");
    		  response.setMessage("found reel");
    		  response.setReels(reel);
    	  }else {   
    		  throw new ReelException("no reel found", "400");
    	  }
    	  return response;
      }
      
      public ReelResponse getReelsByUserId(int userId)throws ReelException {
    	  ReelResponse response = null;
    	  List<Reel> reelsById = reelRepo.findByUser_UserId(userId);
    		 if(!reelsById.isEmpty()) {
    			 response = new ReelResponse();
    			 response.setCode("200");
    			 response.setMessage("all reels of user");
    		     response.setReels(reelsById);
    	  }else {
    		  throw new ReelException("no reel found", "400");
    	  }
    	  return response;
      }
      
      public ReelResponse deleteReelOfUser(Long reelId,int userId)throws ReelException,UserException {
    	  ReelResponse response = null;
    	  Reel reel = reelRepo.findById(reelId).get();
    	  if(reel!=null) {
    	   if(reel.getUser().getUserId().equals(userId)) {
    		   System.out.print("-----------------------------"+reel.getUser().getUserId());
    		   reelRepo.delete(reel);
    	        response = new ReelResponse();
    	        response.setCode("200");
    	        response.setMessage("reel deleted");
    	   }else {
    		   throw new UserException("400", "this reel is not posted by this user");
    	   }
    	  }else {
    		  throw new ReelException("400", "reel not found");
    	  }
    	  return response;
      }

	public ReelResponse getFollowingReels(List<Integer> userIds)throws ReelException,UserException {
		ReelResponse response = null;
		
//		 System.out.println("------------------in service--------------");
		 
		 
		List<Reel> allReelPosts = reelRepo.findAllReelsByUserIds(userIds);
		
		System.out.println("----------------"+allReelPosts);
		
		if(allReelPosts.size() == 0) {
			throw new ReelException("No reels posted by user", "404");
		}else {
			response = new ReelResponse();
			response.setReels(allReelPosts);
		}
		
	   return response;
	}
	
	public ReelResponse likedReel(Long reelId, Integer userId)throws ReelException,UserException {
		
		ReelResponse response = null;
		
		 Reel reel = reelRepo.findById(reelId).get();
		 UserDetail user = userService.findByUserId(userId).getUserResponse();
		 
		 UserDto userDto = new UserDto();
		 userDto.setEmail(user.getEmail());
		 userDto.setName(user.getName());
		 userDto.setUserId(user.getUserId());
		 userDto.setUserImage(user.getProfileImg());
		 userDto.setUsername(user.getUserName());
		 
		 if (!reel.getUserLikedReel().contains(userDto)) {
			    reel.getUserLikedReel().add(userDto);
			    reelRepo.save(reel);
			}
		  response = new ReelResponse();
		  response.setCode("200");
		  response.setMessage("reel is liked");
		  response.setSingleReel(reel);
		
		return response;
	}
	
    public ReelResponse unlikedReel(Long reelId, Integer userId)throws ReelException,UserException {
		
		ReelResponse response = null;
		
		 Reel reel = reelRepo.findById(reelId).get();
		 UserDetail user = userService.findByUserId(userId).getUserResponse();
		 
		 UserDto userDto = new UserDto();
		 userDto.setEmail(user.getEmail());
		 userDto.setName(user.getName());
		 userDto.setUserId(user.getUserId());
		 userDto.setUserImage(user.getProfileImg());
		 userDto.setUsername(user.getUserName());
		 
	     reel.getUserLikedReel().remove(userDto);
	     reelRepo.save(reel);
			
		 response = new ReelResponse();
		  response.setCode("200");
		  response.setMessage("reel is unliked");
		  response.setSingleReel(reel);
		
		return response;
	  }
    
     public UserResponse savedReel(Long reelId, Integer userId)throws UserException, ReelException{
		
		System.out.println("-----------------------inside saved post method-----------------");
		
		UserResponse response = new UserResponse();
		
		Reel reel = reelRepo.findById(reelId).get();
		
		UserDetail user = userService.findByUserId(userId).getUserResponse();
		
		if(!user.getSavedReel().contains(reel)) {
			user.getSavedReel().add(reel);
			userRepo.save(user);

		}
		response.setMessage("saved reel");
		response.setUserResponse(user);
		return response;
	}
	
	public UserResponse unsavedReel(Long reelId, Integer userId)throws ReelException,UserException{
		
        UserResponse response = new UserResponse();
		
		Reel reel = reelRepo.findById(reelId).get();
		UserDetail user = userService.findByUserId(userId).getUserResponse();
		
		System.out.println("-----------------"+user);
		if(user.getSavedReel().contains(reel)) {
			user.getSavedReel().remove(reel);
			userRepo.save(user);
		}
		response.setMessage("removed reel");
		return response;
	}
   }
