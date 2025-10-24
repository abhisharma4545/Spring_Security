 package com.e.security;

import java.util.HashMap;
import java.util.Map;

public class JwtService {

	
	
	public String generateToken(String username) {
		Map<String, Object> claims = new HashMap<String, Object>();
		return createToken(claims,username);
	}
	
	
	private String createToken(Map<String, Object> claims,String username) {
		return jwts.b
	}
}
