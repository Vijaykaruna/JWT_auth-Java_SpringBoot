package com.example.demo.user.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.user.entity.UserEntity;

@Service
public interface UserService {

	String signInUser(UserEntity user);
	
	List<UserEntity> getUsersInfo();
}
