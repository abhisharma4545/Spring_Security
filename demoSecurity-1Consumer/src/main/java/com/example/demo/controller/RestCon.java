package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RestCon {

	@GetMapping("/contact")
	public String getContact() {
		return "+91 56457575";
	}
	
	@GetMapping("/greet")
	public String greet() {
		return "greet method";
	}
}
