package com.example.InstagramClone.config;

import java.io.IOException;
import java.util.List;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.filter.OncePerRequestFilter;

//import com.example.InstagramClone.modal.UserDetail;
import com.example.InstagramClone.service.UserAuthentication;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class JwtTokenValidationFilter extends OncePerRequestFilter{
	
	@Autowired
	private UserAuthentication userAuthentication;
	
	@Autowired
	private JwtUtils jwtUtils;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		
		try {
			String jwt = parseJwt(request);
			
			 if(jwt != null && jwtUtils.validateJwtToken(jwt)) {
				 
				  String username = jwtUtils.getUsernameFromToken(jwt);
			   
			      UserDetails user = userAuthentication.loadUserByUsername(username);
			    
			      log.info("...................>>>>>>"+user);
			   
			      Authentication auth = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
			   
			      SecurityContextHolder.getContext().setAuthentication(auth);
			      log.info("Parsed Username from Token: " + username);
			   
			 }
				
		}catch (Exception e) { 
			logger.error("Invalid token...",e);
		}
		filterChain.doFilter(request, response);
	}

	protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException{
		
		return request.getServletPath().equals("/signIn");
		
	}
	
	private String parseJwt(HttpServletRequest request) {
		String jwt = jwtUtils.getJwtFromHeader(request);
		log.info("AuthTokenFilter.java: {}",jwt);
		return jwt;
	}
	
}
