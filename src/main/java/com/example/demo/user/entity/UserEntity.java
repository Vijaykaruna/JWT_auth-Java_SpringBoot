package com.example.demo.user.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="TODO_USERS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserEntity {

	@Id
	@Column(name="USERID")
	private long userId;
	
	@Column(name="USERNAME")
	private String userName;
	
	@Column(name="USEREMAIL")
	private String userEmail;
	
	@Column(name="USERPASSWORD")
	private String userPassword;
}
