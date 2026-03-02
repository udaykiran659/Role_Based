package com.example.demo.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.UserInformation.UserInformationProject;

import com.example.demo.service.AuthenticationService;

@RestController
public class AuthenticationController {
	
	AuthenticationService authServ;
	
	public AuthenticationController(AuthenticationService authServ) {
		this.authServ = authServ;
	}
	
	@PostMapping("/login")
	public String login(@RequestBody UserInformationProject userinfo) {
		return authServ.authUser(userinfo);
		
	}
}
