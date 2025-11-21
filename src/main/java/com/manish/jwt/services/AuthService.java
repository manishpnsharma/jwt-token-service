package com.manish.jwt.services;
import com.manish.jwt.entities.User;
import com.manish.jwt.dto.AuthResponseDto;
import com.manish.jwt.dto.SignupRequestDto;

public interface AuthService {
	void userSignup(SignupRequestDto signupRequestDto);
	AuthResponseDto userLogin(User user);
}