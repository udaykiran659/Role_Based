package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.UserInformation.UserInformationProject;
import com.example.demo.repository.UserRepository;
import com.example.demo.entity.Role;
import com.example.demo.entity.User;
@Service
public class AuthenticationService {
	
	UserRepository userRepo;
	
	public AuthenticationService(UserRepository userRepo) {
		this.userRepo = userRepo;
	}
	
	public String authUser(UserInformationProject userInfo) {
		User user = userRepo.findByName(userInfo.getName()).orElse(null);
		if (user == null) {
			return "User Not found";
		}
		
		if (user.getPassword().equals(userInfo.getPassword())) {
			
			if (user.getRole() == Role.ADMIN) {
				return "WelCome Admin";
			} else {
				return "User";
			}
		}
		
		else {
			return "Invalid credentails";
		}
	}
	
}
