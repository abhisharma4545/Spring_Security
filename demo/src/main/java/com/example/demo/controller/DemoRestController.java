package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
//import org.springframework.web.bind.annotation.RestController;

@Controller
public class DemoRestController {
	
	  @ResponseBody
	  @GetMapping("/msg")
      public String getMsg() {
		  System.out.println("democintroller");
    	  return "good morning";    
      }
}
   