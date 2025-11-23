package com.example.demo.user.custom.service;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.example.demo.user.entity.UserEntity;
import com.example.demo.user.repository.UserRepository;

@Component
public class CustomUserDetailsService implements UserDetailsService{
	
	@Autowired
	private UserRepository repository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		UserEntity byUser = repository.findByUserName(username)
		.orElseThrow(() -> new UsernameNotFoundException("User Not found"));
		
		return new User(byUser.getUserName(),byUser.getUserPassword(), new ArrayList<>());
	}
	

}
