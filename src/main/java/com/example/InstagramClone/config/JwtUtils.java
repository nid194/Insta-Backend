package com.example.InstagramClone.config;

import java.security.Key;
import java.util.Date;

import javax.crypto.SecretKey;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.example.InstagramClone.Repository.DetailRepo;
import com.example.InstagramClone.modal.UserDetail;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;

@Component
public class JwtUtils {

private static final org.slf4j.Logger logger = LoggerFactory.getLogger(JwtUtils.class);
	
   @Autowired
    private DetailRepo detailRepo;

	@Value("${spring.app.jwtExpirationMs}")
	private int jwtExpirationMs;
	
	public String getJwtFromHeader(HttpServletRequest request) {
		
		String bearerToken = request.getHeader(securityContext.HEADER);
		if(bearerToken !=null && bearerToken.startsWith("Bearer ")) {
		  return bearerToken.substring(7);
		}
		return null;
	}
	
	public String generateTokenFromUsernameorEmail(UserDetail userDetail) {
		
		String subject;
		
	        subject = userDetail.getUserName();
	        subject = userDetail.getEmail();
	    
		return Jwts.builder()
				.subject(subject)
				.issuedAt(new Date())
				.expiration(new Date((new Date()).getTime()+jwtExpirationMs))
				.signWith(key())
				.compact();
	}
	
	public String getUsernameFromToken(String token) {
		return Jwts.parser().verifyWith((SecretKey) key()).build().parseSignedClaims(token).getPayload().getSubject();
	}
	
	public boolean validateJwtToken(String authToken) {
		try {
			Jwts.parser().verifyWith((SecretKey) key()).build().parseSignedClaims(authToken);
			 return true;	
		}catch (MalformedJwtException e) {
			logger.error("Invalid Jwt token: {}",e.getMessage());
		}catch(ExpiredJwtException e) {
			logger.error("token is expired: {}",e.getMessage());
		}catch(UnsupportedJwtException e) {
			logger.error("token is unsupported: {}",e.getMessage());
		}catch(IllegalArgumentException e) {
			logger.error("Jwt claims is empty: {}",e.getMessage());
		}
		return false;
	}

	private Key key() {
		return  Keys.hmacShaKeyFor(Decoders.BASE64.decode(securityContext.JWT_KEY));
	}
	
	public Integer getUserIdFromToken(String token) {
		String headerToken = token;
	    if (headerToken != null && headerToken.startsWith("Bearer ")) {
	        token = headerToken.substring(7).trim(); // clean token
	    }
	    String identifier = Jwts.parser()
	            .verifyWith((SecretKey) key())
	            .build()
	            .parseSignedClaims(token)
	            .getPayload()
	            .getSubject();

	    // Step 2: try fetching user by username
	    UserDetail user = detailRepo.findByUserName(identifier);
	    if (user == null) {
	        user = detailRepo.findByEmail(identifier);
	    }

	    if (user == null) {
	        throw new UsernameNotFoundException("User not found: " + identifier);
	    }

	    // Step 3: return the userId
	    return user.getUserId();
	}

}
