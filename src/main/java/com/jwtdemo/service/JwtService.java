package com.jwtdemo.service;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.jwtdemo.entity.User;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

	private static final String Secret_Key="lkjhgfdwwertyuioohcxcvnmnfdkjqwertyuikjbvdvbxcbndfgnmsdvb";
	
	private SecretKey getSigningKey() {
		
		return Keys.hmacShaKeyFor(Secret_Key.getBytes(StandardCharsets.UTF_8));
	}
	public String generateToken(User user) {
		
		return Jwts.builder()
				.subject(user.getUsername())
				.claim("role", user.getAuthorities().iterator().next().getAuthority())
				.issuedAt(new Date())
				.expiration(
			     new Date(System.currentTimeMillis()+1000*60))
				.signWith(getSigningKey()).compact();
		
	}
	
	public String extractUserName( String token) {
		
		return Jwts.parser()
				.verifyWith(getSigningKey())
				.build()
				.parseSignedClaims(token)
				.getPayload()
				.getSubject();
		
	}
	public boolean isTokenValid(String token , UserDetails details) {
		
		String userName = extractUserName(token);
		return userName.equals(details.getUsername()) && !isTokenExpired(token);
		
	}
	public boolean isTokenExpired(String token) {
	    return extractExpiration(token).before(new Date());
	}
	public Date extractExpiration(String token) {

	    return Jwts.parser()
	            .verifyWith(getSigningKey())
	            .build()
	            .parseSignedClaims(token)
	            .getPayload()
	            .getExpiration();
	}
}
