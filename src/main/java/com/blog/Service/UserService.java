package com.blog.Service;

import java.util.List;

import com.blog.entity.User;
import com.blog.payloads.UserDto;

public interface UserService {
	
	UserDto registerCreateUser(UserDto user);
	
	UserDto createUser(UserDto user );//normal password store db
	
	UserDto updateUser(UserDto user,Integer userId);
	
	UserDto getUserbyid(Integer userId);
	
	List<UserDto>  getallUser();
	
	void deleteuserbyid(Integer userId);

	User getUserByEmail(String email);
 
}
