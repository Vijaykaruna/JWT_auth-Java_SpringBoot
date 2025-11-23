package com.example.demo.user.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.user.entity.UserEntity;
import com.example.demo.user.service.UserServiceImplements;

@RestController
@RequestMapping("/users")
public class UserController {

	@Autowired
	private UserServiceImplements userService;
	
	@PostMapping("/add_user")
	public String signIn(@RequestBody UserEntity user) {
		String inUser = userService.signInUser(user);
		return inUser;
	}
	
	@GetMapping("/all_user")
	public List<UserEntity> userInfo() {
		List<UserEntity> usersInfo = userService.getUsersInfo();
		return usersInfo;
	}
}
