package com.example.InstagramClone.controller;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.example.InstagramClone.Repository.DetailRepo;
import com.example.InstagramClone.config.JwtUtils;
import com.example.InstagramClone.config.securityContext;
import com.example.InstagramClone.dao.TokenResponse;
import com.example.InstagramClone.dto.UserDto;
import com.example.InstagramClone.modal.UserDetail;
import com.example.InstagramClone.service.UserAuthentication;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@RestController
public class AuthController {

	@Autowired
	private UserAuthentication userDetail;

	@Autowired
	private DetailRepo userRepo;

	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private JwtUtils jwtUtils;

	@PostMapping("/signUp")
	public ResponseEntity<UserDetail> signup(@RequestBody UserDetail detail) throws UsernameNotFoundException {

		detail.setPassword(passwordEncoder.encode(detail.getPassword()));
		  UserDetail user = userDetail.signUp(detail);

		return new ResponseEntity<UserDetail>(user,HttpStatus.OK);
	}

	@PostMapping("/signIn")
	public ResponseEntity<?> signIn(@RequestBody UserDetail detail) throws BadCredentialsException {

		
		if ((detail.getEmail() == null || detail.getEmail().isBlank()) && (detail.getUserName() == null || detail.getUserName().isEmpty())) {
			System.out.println("Incoming body: email=" + detail.getEmail() + ", username=" + detail.getUserName() + ", password=" + detail.getPassword());
			throw new BadCredentialsException("Username or email must be provided");
		}
         System.out.println("email-------------------"+detail.getEmail());
         
         UserDetail user = detail.getEmail() != null && !detail.getEmail().isEmpty() ? userRepo.findByEmail(detail.getEmail()) : userRepo.findByUserName(detail.getUserName()); 

		if (user == null) {
			throw new BadCredentialsException("Invalid username/email or password");
		}

		if (!passwordEncoder.matches(detail.getPassword(), user.getPassword())) {
			throw new BadCredentialsException("Invalid email or password");
		}	
		
		String jwtTokenString = jwtUtils.generateTokenFromUsernameorEmail(user);		
		
		TokenResponse response = new TokenResponse();
		response.setStatus("success");
		response.setToken(jwtTokenString);
		
		return new ResponseEntity<>(response,HttpStatus.OK);
	}
}
