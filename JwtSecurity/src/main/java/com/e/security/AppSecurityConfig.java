package com.e.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.e.Service.CustomerService;

import lombok.SneakyThrows;

@Configuration
@EnableWebSecurity
public class AppSecurityConfig {
	   @Autowired
	  private CustomerService customerService;
	
	   @Bean
	public BCryptPasswordEncoder  pwdEncoder() {
		return new BCryptPasswordEncoder();
		
	   }
	   
	   @Bean
	   public AuthenticationProvider authenticationProvider() {
		   DaoAuthenticationProvider authenticationProvider = new DaoAuthenticationProvider();
		   authenticationProvider.setUserDetailsService(customerService);
		   authenticationProvider.setPasswordEncoder(pwdEncoder());
		   return authenticationProvider;
	   }
	   
      @Bean 
	 public AuthenticationManager authManager(AuthenticationConfiguration config) throws Exception {
		 return config.getAuthenticationManager();
	 }
	
    @Bean
	public SecurityFilterChain security(HttpSecurity http) throws Exception{
    	 http.authorizeHttpRequests((req)->{
    		 req.requestMatchers("/api/register","/api/login")
    		 .permitAll()
    		 .and()
    		 .authorizeHttpRequests().requestMatchers("/api/**")
    		 .authenticated()
    		 .and()
    		 .sessionManagement()
    		 .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
    		 .and()
    		 .authenticationProvider(AuProvider())
    		 .anyRequest()
    		 .authenticated();
    	 });
    	
		return http.csrf().disable().build();
		
		
	}
	 
}
