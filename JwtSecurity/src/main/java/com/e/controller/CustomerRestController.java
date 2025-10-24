package com.e.controller;

import org.springframework.security.core.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.e.Service.CustomerService;
import com.e.entity.Customer;
import com.e.security.JwtService;

@RestController
@RequestMapping("/api")
public class CustomerRestController {
	
	@Autowired
	private CustomerService customerService;
	
	@Autowired
	private  AuthenticationManager authManager;
	
	@Autowired
	private JwtService jwt;
	
	@GetMapping("/welcome")
	public String welcome() {
		return "welcome to jwt security";
	}
	
	@PostMapping("/login")
	public ResponseEntity<String> login(@RequestBody Customer c){
	    UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(c.getUname(), c.getPwd());
	    
	             try {
	              Authentication authenticate = authManager.authenticate(token);
	              
	             
	             boolean status = authenticate.isAuthenticated();
	             if(status) {
	            	 
	            	 String jwtToken = jwt.generateToken(c.getUname()); 
	            	 return new ResponseEntity<String>(jwtToken, HttpStatus.OK);
	            	 
	             }
	             }catch (Exception e) {
					// TODO: handle exception
				}
	             
	             
	            	 return new ResponseEntity<String>("Login failed",HttpStatus.BAD_REQUEST);
	            
	}

	@PostMapping("/register")
	public ResponseEntity<String> registerCustomer(@RequestBody Customer c){
		boolean status = customerService.saveCustomer(c);
		
		if(status) {
			return new ResponseEntity<String>("Success",HttpStatus.CREATED);
		}else {
			return new ResponseEntity<String>("failed",HttpStatus.INTERNAL_SERVER_ERROR);
			
		}
	}
	
	

}
