package com.manish.jwt.services;

import com.manish.jwt.entities.User;

public interface UserService {
	boolean isUserExists(String userName);
	boolean isEmailTaken(String email);
	User save(User user);

}