package com.manish.jwt.services;

import com.manish.jwt.entities.User;
import com.manish.jwt.repository.UserRepository;
import org.springframework.stereotype.Service;
@Service
public class UserServiceImpl implements UserService {
	private final UserRepository userRepository;
	UserServiceImpl(UserRepository userRepository){
		this.userRepository = userRepository;
	}
	@Override
	public boolean isUserExists(String userName) {
		return userRepository.existsByUserName(userName);
	}

	@Override
	public boolean isEmailTaken(String email) {
		// TODO Auto-generated method stub
		return userRepository.existsByEmail(email);
	}
	@Override
	public User save(User user) {
		// TODO Auto-generated method stub
		return userRepository.save(user);
	}

}