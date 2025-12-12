package com.codegnan.service;

import java.util.List;

import com.codegnan.dto.UserDto;

public interface UserService {

	UserDto save(UserDto userDto);
	UserDto findById(Integer userId);
	UserDto update(Integer userId,UserDto user);
	UserDto findByUsername(String username);
	List<UserDto> findAll();
}
// UserService userSErvice = new UserServiceImpl();