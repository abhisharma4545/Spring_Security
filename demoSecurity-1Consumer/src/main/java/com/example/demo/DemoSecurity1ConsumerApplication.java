package com.example.demo;


import org.springframework.http.HttpHeaders;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class DemoSecurity1ConsumerApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoSecurity1ConsumerApplication.class, args);
		
//		HttpHeaders headers = new HttpHeaders();
//		headers.setBasicAuth("abhi","abhi@45");
//		
//		HttpEntity<String> entity = new HttpEntity<>(headers);
//		String apiUrl = "http://localhost:9090/msg";
//		RestTemplate rt = new RestTemplate();
//		ResponseEntity<String> response = rt.exchange(apiUrl, HttpMethod.GET, entity, String.class);
//		
//		System.out.println(response.getBody());
//		System.out.println("mAIN END");
	}

}
