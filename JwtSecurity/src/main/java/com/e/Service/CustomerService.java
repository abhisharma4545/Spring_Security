package com.e.Service;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.e.Repository.CustomerRepository;
import com.e.entity.Customer;

@Service
public class CustomerService implements UserDetailsService{
	
	@Autowired
	private BCryptPasswordEncoder pwdEncoder;
	
	@Autowired
	private CustomerRepository customerRepo;
	
	public boolean saveCustomer(Customer c) {
		
		String encodePwd = pwdEncoder.encode(c.getPwd());
		c.setPwd(encodePwd);
		Customer savedCustomer =customerRepo.save(c);
		return  savedCustomer.getCid() != null;
	}

	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
	Customer c	=customerRepo.findByEmail(email);
	return new User(c.getUname(), c.getPwd(), Collections.emptyList()); 
	}
	

}
