package com.base.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import com.base.JwtSecurityAshokitApplication;
import com.base.Util.JwtUtil;
import com.base.model.AuthenticationRequest;
import com.base.model.AuthenticationResponse;
import com.base.security.MyUserDetailsService;

@RestController
public class MYRestController {

    
	
	@Autowired
	private JwtUtil jwtutil;
	
	@Autowired
	private AuthenticationManager authManger;
	
	@Autowired
	private MyUserDetailsService myuserdetails;

    public MYRestController(){
	   
   }
	
	@PostMapping("/authenticate")
	public ResponseEntity<?> authentication(@RequestBody AuthenticationRequest request) throws Exception{
		  
		if (request.getUsername() == null || request.getPassword() == null) {
	        return ResponseEntity
	                .badRequest()
	                .body("{\"error\":\"Username or password cannot be empty\"}");
	    }
		try{
			authManger.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
			
			 
		}catch (Exception e) {
			// TODO: handle exception
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
			.body("{\"error\":\"Invalid credentials\"}");
		}
		UserDetails userDetails  = myuserdetails.loadUserByUsername(request.getUsername());
		
		String jwt = jwtutil.generateToken(userDetails);
		
		AuthenticationResponse response = new AuthenticationResponse(jwt);
		System.out.print(response);
		return new ResponseEntity<AuthenticationResponse>(response, HttpStatus.OK);
         
	}
	
	@GetMapping("/hello")
	public String sayHello() {
		return "Hello World";
	}

}
