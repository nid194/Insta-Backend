package com.example.InstagramClone.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.event.PublicInvocationEvent;
import org.springframework.stereotype.Service;
import com.example.InstagramClone.Repository.DetailRepo;
import com.example.InstagramClone.constants.ErrorCode;
import com.example.InstagramClone.dao.ErrorFields;
import com.example.InstagramClone.dao.Response;
import com.example.InstagramClone.dao.UserResponse;
import com.example.InstagramClone.dto.UserDto;
import com.example.InstagramClone.exception.UserException;
import com.example.InstagramClone.modal.UserDetail;
import com.example.InstagramClone.modal.UsersPost;
//import com.example.InstagramClone.security.JwtTokenClaims;
//import com.example.InstagramClone.security.jwtTokenProvider;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class UserService {

	@Autowired
	private DetailRepo repo;
	
//	@Autowired
//	private jwtTokenProvider jwtTokenProvider;
	

	public UserResponse findByUserId(Integer userId) {
		UserResponse userResponse = null;

		UserDetail users = repo.findById(userId).get();
		try {
			userResponse = new UserResponse();
			userResponse.setCode("200");
			userResponse.setMessage("here are the details of the user");
			userResponse.setUserResponse(users);
		} catch (Exception e) {
			new Response("fail","invalid/wrong user id", null,null, List.of(fillerror(ErrorCode.InvalidOrWrongUserId)));
		}
		return userResponse;
	}

	public Response findByUsername(String username) {

		Response response = new Response();
		UserResponse user = null;
		try {
			user = new UserResponse();
			UserDetail userByUsername = repo.findByUserName(username);

			if (null != userByUsername) {
				user.setMessage("Here are the details of the user by username");
				user.setUserResponse(userByUsername);
				user.setCode("200");
				response.setSingleuserResponse(user);
			} else {
				response.setStatus("Fail");
				response.setError(List.of(fillerror(ErrorCode.NotFound)));
			}

		} catch (Exception e) {
//			new Response(null, null, "invalid/wrong user_id", null, List.of(fillerror(ErrorCode.NotFound)));
			log.error("",e);
		}
		return response;
	}

	public Response followUser(Integer reqId, Integer followUserId) {
		UserResponse userResponse = new UserResponse();
		Response response = new Response();
		try {
			UserDetail followerUser = findByUserId(reqId).getUserResponse();
			UserDetail followeeUser = findByUserId(followUserId).getUserResponse();

			UserDto follower = new UserDto();
			follower.setEmail(followerUser.getEmail());
			follower.setName(followerUser.getName());
			follower.setUserId(followerUser.getUserId());
			follower.setUserImage(followerUser.getProfileImg());
			follower.setUsername(followerUser.getUserName());

			UserDto following = new UserDto();
			following.setEmail(followeeUser.getEmail());
			following.setName(followeeUser.getName());
			following.setUserId(followeeUser.getUserId());
			following.setUserImage(followeeUser.getProfileImg());
			following.setUsername(followeeUser.getUserName());


			followerUser.getFollowing().add(following);
			followeeUser.getFollower().add(follower);
			
			repo.save(followeeUser);
			repo.save(followerUser);

			userResponse.setCode("200");
			userResponse.setMessage("started following user");

			response.setSingleuserResponse(userResponse);

		} catch (Exception e) {
			new Response("fail","invalid/wrong user_id",null,null,List.of(fillerror(ErrorCode.InvalidOrWrongUserId)));
		}

		return response;
	}

	public Response unfollowUser(Integer reqId, Integer unfollowUserId)throws UserException {
		UserResponse userResponse = new UserResponse();
		Response response = new Response();
		try {
		        	UserDetail reqUser = findByUserId(reqId).getUserResponse();
			        UserDetail followeeUser = findByUserId(unfollowUserId).getUserResponse();

			         UserDto follower = new UserDto();
		             follower.setEmail(reqUser.getEmail());
			         follower.setName(reqUser.getName());
			         follower.setUserId(reqUser.getUserId());
			         follower.setUserImage(reqUser.getProfileImg());
			         follower.setUsername(reqUser.getUserName());

			         UserDto following = new UserDto();
			         following.setEmail(followeeUser.getEmail());
			         following.setName(followeeUser.getName());
			         following.setUserId(followeeUser.getUserId());
			         following.setUserImage(followeeUser.getProfileImg());
			         following.setUsername(followeeUser.getUserName());
			         
//			         System.out.println("Before unfollow: " + reqUser.getFollower());
//			         System.out.println("Trying to remove: " + following);
//			         System.out.println("Contains? " + reqUser.getFollower().contains(following));

			         reqUser.getFollowing().remove(following);
			         followeeUser.getFollower().remove(follower);
			         
			         repo.save(reqUser);
			         repo.save(followeeUser);
  
			         userResponse.setCode("200");
			         userResponse.setMessage("unfollowed user");

			         response.setSingleuserResponse(userResponse);

		} catch (Exception e) {
			throw new UserException("User not found: " + e.getMessage(), "404");
		}

		return response;
	}

	public UserResponse findAllUser() {
		UserResponse userResponse = null;
		Response response = new Response();
		try {
			List<UserDetail> allUserDetails = repo.findAll();
			if (allUserDetails != null) {
				userResponse = new UserResponse();
				userResponse.setCode("200");
				userResponse.setMessage("details of all user");
				userResponse.setUsersResponse(allUserDetails);
			} else {
				response.setStatus("Fail");
				response.setError(List.of(fillerror(ErrorCode.Failuser)));
			}
		} catch (Exception e) {
			e.printStackTrace();
			response.setStatus("Fail");
		}
		return userResponse;
	}

	public UserResponse searchUser(String query)throws UserException {
		UserResponse userResponse = new UserResponse();
		try {
			List<UserDetail> search = repo.findByQuery(query);
			if (search.size() != 0) {
				userResponse.setCode("200");
				userResponse.setMessage("details of the user");
				userResponse.setUsersResponse(search);

			} else {
				throw new UserException("400","user not found");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return userResponse;
	}

	public Response updateUserDetails(UserDetail reqUser, UserDetail dbUser)throws UserException {

		UserResponse userResponse = null;
		Response response = new Response();
		if(dbUser != null) {
			List<String> updateMessages = new ArrayList<>();

	        if (reqUser.getEmail() != null && !Objects.equals(reqUser.getEmail(), dbUser.getEmail())) {
	        	dbUser.setEmail(reqUser.getEmail());
	            updateMessages.add("Your email has been updated.");
	        }
	        if (reqUser.getBio() != null && !Objects.equals(reqUser.getBio(), dbUser.getBio())) {
	        	dbUser.setBio(reqUser.getBio());
	            updateMessages.add("Your bio has been updated.");
	        }

	        if (reqUser.getName() != null && !Objects.equals(reqUser.getName(), dbUser.getName())) {
	        	dbUser.setName(reqUser.getName());
	            updateMessages.add("Your name has been updated.");
	        }

	        if (reqUser.getProfileImg() != null && !Objects.equals(reqUser.getProfileImg(), dbUser.getProfileImg())) {
	        	dbUser.setProfileImg(reqUser.getProfileImg());
	            updateMessages.add("Your profile image has been updated.");
	        }

	        if (reqUser.getStory() != null && !Objects.equals(reqUser.getStory(), dbUser.getStory())) {
	        	dbUser.setStory(reqUser.getStory());
	            updateMessages.add("Your story has been uploaded.");
	        }

	        if (reqUser.getUserName() != null && !Objects.equals(reqUser.getUserName(), dbUser.getUserName())) {
	        	dbUser.setUserName(reqUser.getUserName());
	            updateMessages.add("Your username has been updated.");
	        }

	        dbUser.setFollowing(reqUser.getFollowing());
	        dbUser.setFollower(reqUser.getFollower());
			
			repo.save(dbUser);

			userResponse = new UserResponse();
			userResponse.setCode("200");
			userResponse.setUserResponse(dbUser); 
			
			response.setStatus("success");
			response.setSingleuserResponse(userResponse);
			
		}else {
			response.setStatus("Fail");
			response.setError(List.of(fillerror(ErrorCode.UserIdNotFound)));
			throw new UserException("couldn't update,user id not found" + response.getError(), "404");
		}

		return response;
	}

	public UserResponse findUserProfile(Integer userId)throws UserException {
		
		UserResponse userResponse = null;
       
          UserDetail user = findByUserId(userId).getUserResponse();
       
       if(user == null) {
    	   throw new UserException("400","user profile not found");
       }
       else {
    	   userResponse = new UserResponse();
    	   userResponse.setUserResponse(user);
       }
		return userResponse;
	}
	
	public UserResponse registerUser(UserDetail user)throws UserException {
		
		UserResponse response = null;
		UserDetail userEmail = repo.findByEmail(user.getEmail()); 
		if(userEmail == null) {
			throw new UserException("400","email not found");
		}
		UserDetail newUser = new UserDetail();
		newUser.setEmail(user.getEmail());
		newUser.setPassword(user.getPassword());
		newUser.setName(user.getName());
		newUser.setUserName(user.getUserName());
		UserDetail u= repo.save(newUser);
		
		response = new UserResponse();
		response.setMessage("success");
		response.setUserResponse(u);
		
		return response;
		
	}
	public ErrorFields fillerror(ErrorCode error) {
		return new ErrorFields(error.getFieldname(), error.getFieldCode(), error.getFieldDesc());
	}

}
