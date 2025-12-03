package com.example.InstagramClone.controller;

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
import com.example.InstagramClone.dao.ReelResponse;
import com.example.InstagramClone.dao.UserResponse;
import com.example.InstagramClone.exception.ReelException;
import com.example.InstagramClone.exception.UserException;
import com.example.InstagramClone.modal.Reel;
import com.example.InstagramClone.service.ReelService;

@RestController
@RequestMapping("/api/reel")
public class ReelController {

	@Autowired
    private ReelService reelService;
	
	@Autowired
	private JwtUtils jwtUtils;
	
	@PostMapping("/addNewReel")
	public ResponseEntity<ReelResponse> createReel(@RequestBody Reel reel,@RequestHeader("Authorization") String token)throws ReelException{
		
		Integer user = jwtUtils.getUserIdFromToken(token); 
		ReelResponse newReel = reelService.createReel(reel, user);
		
		return new ResponseEntity<>(newReel,HttpStatus.OK);
	}
	
	@GetMapping("/getAllReel")
	public ResponseEntity<ReelResponse> getReels(@RequestHeader("Authorization") String token)throws ReelException{
		
		ReelResponse findReel = reelService.getReels();
		
		return new ResponseEntity<>(findReel,HttpStatus.OK);
	}
	
	@DeleteMapping("/deleteReel")
	public ResponseEntity<ReelResponse> deleteReel(@RequestParam Long reelId,@RequestHeader("Authorization") String token)throws ReelException,UserException{
		
		Integer user = jwtUtils.getUserIdFromToken(token); 
		ReelResponse findReel = reelService.deleteReelOfUser(reelId, user);
		
		return new ResponseEntity<>(findReel,HttpStatus.OK);
	}
	
	@GetMapping("/getAllReelofUser")
	public ResponseEntity<ReelResponse> getReelByUserId(@RequestHeader("Authorization") String token)throws ReelException{
		
		Integer user = jwtUtils.getUserIdFromToken(token); 
		ReelResponse singelUserReel = reelService.getReelsByUserId(user);
		
		return new ResponseEntity<>(singelUserReel,HttpStatus.OK);
	}
	
	@GetMapping("/getReelsofUsers")
	public ResponseEntity<ReelResponse> getReelsofFollowingUser(@RequestParam List<Integer> userIds)throws UserException,ReelException{
		 
		ReelResponse response = reelService.getFollowingReels(userIds);
		return new ResponseEntity<>(response ,HttpStatus.OK);
	}
	
	@PostMapping("/likeReel")
	public ResponseEntity<ReelResponse> getLikedReels(@RequestParam Long reelId, @RequestHeader("Authorization") String token)throws UserException,ReelException{
		
		 Integer user = jwtUtils.getUserIdFromToken(token); 
		
        ReelResponse likedReel = reelService.likedReel(reelId, user);
		
		return new ResponseEntity<>(likedReel,HttpStatus.OK);
	}
	
	@PostMapping("/unlikeReel")
	public ResponseEntity<ReelResponse> getunLikedReels(@RequestParam Long reelId, @RequestHeader("Authorization") String token)throws UserException,ReelException{
		
		 Integer user = jwtUtils.getUserIdFromToken(token); 
		
        ReelResponse unlikedReel = reelService.unlikedReel(reelId, user);
		
		return new ResponseEntity<>(unlikedReel,HttpStatus.OK);
	}
	
	@PutMapping("/savedReel")
	public ResponseEntity<UserResponse> getsavedReels(@RequestParam Long reelId, @RequestHeader("Authorization") String token)throws UserException,ReelException{
		
		 Integer user = jwtUtils.getUserIdFromToken(token); 
		
          UserResponse savedReels = reelService.savedReel(reelId, user);
		
		return new ResponseEntity<>(savedReels,HttpStatus.OK);
	}
	
	@PutMapping("/unsavedReel")
	public ResponseEntity<UserResponse> getunsavedReels(@RequestParam Long reelId, @RequestHeader("Authorization") String token)throws UserException,ReelException{
		
		 Integer user = jwtUtils.getUserIdFromToken(token); 
		
          UserResponse unsavedReels = reelService.unsavedReel(reelId, user);
		
		return new ResponseEntity<>(unsavedReels,HttpStatus.OK);
	}
}
