package com.example.InstagramClone.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.InstagramClone.Repository.DetailRepo;
import com.example.InstagramClone.modal.UserDetail;

@Service
public class UserAuthentication implements UserDetailsService{
	
	@Autowired
	private DetailRepo userRepo;

	@Override
	public UserDetails loadUserByUsername(String usernameOrEmail) throws UsernameNotFoundException {
		
		com.example.InstagramClone.modal.UserDetail user = userRepo.findByEmail(usernameOrEmail);
		
		if (user == null) {
            user = userRepo.findByUserName(usernameOrEmail); // add this method in your repo
        }

		
		if(user != null) {

			List<GrantedAuthority> authorities = new ArrayList<>();
			
			return new User(user.getEmail(), user.getPassword(), authorities);
		}
		
		throw new BadCredentialsException("user not found with the provided username"+ usernameOrEmail);
	}
	
       public UserDetail signUp(UserDetail details) {
		
    	   details.setProfileImg("C:/React/insta/uploads/daisy.jpg");
		   return userRepo.save(details);
		 
	}

	


}
