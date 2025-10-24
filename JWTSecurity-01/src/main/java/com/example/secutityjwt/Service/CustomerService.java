package com.example.secutityjwt.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.example.secutityjwt.Repository.CustomerRepository;
import com.example.secutityjwt.entity.Customer;

public class CustomerService implements UserDetailsService {

	    @Autowired
	   private CustomerRepository custrepo;
	    
	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		   
		   Customer user = custrepo.findByEmail(email).
				   orElseThrow(()->new UsernameNotFoundException("User not found" + email) );
		return new User(user.getEmail(), user.getPwd(), List.of(new SimpleGrantedAuthority(user.getRoles())));
	}

}
