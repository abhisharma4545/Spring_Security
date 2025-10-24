package com.base.filter;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.base.Util.JwtUtil;
import com.base.security.MyUserDetailsService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtRequestFilter extends OncePerRequestFilter {
	
	     @Autowired
	    public MyUserDetailsService myuserDetails;
	   
	     @Autowired
	     public JwtUtil jwtutil;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		
		     
		
	//	get Authorization header from token
		
		String authHeader = request.getHeader("Authorization");
		
		String username = null;
		String jwt = null;
		// Authorization = Bearer <Token>
		if(authHeader != null && authHeader.startsWith("Bearer ")) {
			jwt = authHeader.substring(7);
			// extract username from tokens
			username = jwtutil.extractUsername(jwt);
			
		}

		//load userdata based on username using UserDeatilsService
		if (username !=null && SecurityContextHolder.getContext().getAuthentication() == null) {
	      UserDetails userdeatils =  myuserDetails.loadUserByUsername(username);
			
	   // validate token with userdetails;
	      if(jwtutil.validateaToken(jwt, userdeatils)) {
	    	  UsernamePasswordAuthenticationToken unamePassToken = new UsernamePasswordAuthenticationToken(userdeatils,null,userdeatils.getAuthorities());
	    	  unamePassToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
	    	  SecurityContextHolder.getContext().setAuthentication(unamePassToken);
	    	  
	      }
	      
		}
		
		
		
		
		filterChain.doFilter(request, response);
		
		
		
		// validate token with userdetails;
	}

}
