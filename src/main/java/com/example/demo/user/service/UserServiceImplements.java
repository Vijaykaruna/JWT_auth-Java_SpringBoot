package com.example.demo.user.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.demo.user.entity.UserEntity;
import com.example.demo.user.repository.UserRepository;

@Component
public class UserServiceImplements implements UserService{
	
	private long nextId;
	
	@Autowired
	private UserRepository repository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	private UserServiceImplements() {
		nextId = 1L;
	}

	@Override
	public String signInUser(UserEntity user) {
		UserEntity entity = new UserEntity();
		entity.setUserId(nextId++);
		entity.setUserName(user.getUserName());
		entity.setUserEmail(user.getUserEmail());
		entity.setUserPassword(passwordEncoder.encode(user.getUserPassword()));
		repository.save(entity);
		return "The "+user.getUserName()+" user account created.";
	}

	@Override
	public List<UserEntity> getUsersInfo() {
		List<UserEntity> all = repository.findAll();
		return all;
	}


}
