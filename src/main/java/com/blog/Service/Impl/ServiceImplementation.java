package com.blog.Service.Impl;

 import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.blog.Exception.ResourceNotFoundException;
import com.blog.Service.UserService;
import com.blog.config.AppConstants;
import com.blog.entity.Role;
import com.blog.entity.User;
import com.blog.payloads.CommentDto;
import com.blog.payloads.RoleDto;
import com.blog.payloads.UserDto;
import com.blog.reprository.CategoryReprository;
import com.blog.reprository.RoleReprository;
import com.blog.reprository.UserReprository;

@Service
 public class ServiceImplementation implements UserService {

 
 
	@Autowired
	private UserReprository userReprository;
	
	@Autowired
	private ModelMapper modelmapper;

	@Autowired
	private RoleReprository roleReprository;

	@Autowired
    private PasswordEncoder passwordEncoder;
	
	
 
	
	
	public UserDto createUser(UserDto userDto)//user object are convert into userDto object we have to create method  
	{
		
		 User user = this.dtoToUser(userDto);

		    // 🔥 VERY IMPORTANT
		    String encodedPassword = passwordEncoder.encode(userDto.getPassword());

		    System.out.println("Encoded Password: " + encodedPassword); // Debug

		    user.setPassword(encodedPassword);

		    User savedUser = this.userReprository.save(user);

		    return this.userToDto(savedUser);
	}

	//update user
	
	@Override
	public UserDto updateUser(UserDto userDto, Integer userId) {
		
		   User user1 =  userReprository.findById(userId)
		            .orElseThrow(() -> 
		                new ResourceNotFoundException("User", "id", userId));
		   
		   user1.setName( userDto.getName());
		   user1.setEmail( userDto.getEmail());
		   user1.setPassword( userDto.getPassword());
		   user1.setAbout( userDto.getAbout());
 
		   User updateUser = userReprository.save(user1);//return user object 
		   UserDto userToDto = userToDto(updateUser);//user object convert  userDto object

		   
 		return userToDto ;
	}
	
	// get user by id

	@Override
	public UserDto getUserbyid(Integer userId) {
		
		//if with the help of id it will not return any value it will throw resource not found exception
		
		User User1 = userReprository.findById(userId).orElseThrow( ()->new ResourceNotFoundException( "user","id",userId));
		
		UserDto userToDto = userToDto(User1);
		
		
 		return userToDto;
	}

	//get all user
	
	@Override
	public List<UserDto> getallUser() {
 
		List<User> userall = userReprository.findAll();
		
 		List<UserDto> userdtos  = userall.stream().map(user->this.userToDto(user)).collect(Collectors.toList());
		
		return userdtos;
	}

	//delete usr by id
	
	@Override
	public void deleteuserbyid(Integer userId) {
 		
		User user = userReprository.findById(userId).orElseThrow( ()->new ResourceNotFoundException( "user","id",userId));
		
		userReprository.delete(user);
		
		
	}
	
	
	//convert  dto object to user object 
	
	public User dtoToUser(UserDto userDto)
	{
		
 		
		User user1 = modelmapper.map(userDto,User.class);
//		
//		User user1 = new User();
//		//manually
//		user1.setId(userDto.getId());
//		user1.setName(userDto.getName());
//		user1.setEmail(userDto.getEmail());
// 		user1.setPassword(userDto.getPassword());
//		user1.setAbout(userDto.getAbout());

		return user1;
	}
	
	//convert  user object to dto object 


	public UserDto userToDto(User user)
	{
		
		UserDto userDto = modelmapper.map(user,UserDto.class);
		
//		UserDto userDto = new UserDto();
//		
//		userDto.setId(user.getId());
//		userDto.setName(user.getName());
//		userDto.setEmail(user.getEmail());
//		userDto.setPassword(user.getPassword());
//		userDto.setAbout(user.getAbout());

		return userDto;
	}

	//register create user
	@Override
	public UserDto registerCreateUser(UserDto userDto)
	{
   
		 User user1 = modelmapper.map(userDto, User.class);
		 
		 //password encode 
		 user1.setPassword(passwordEncoder.encode(userDto.getPassword()));
		// by default normal role
		Role role = roleReprository.findById(AppConstants.NORMAL_USER).get(); //main application method  role create //by default normal_user role provide each and every user beacuse it can pass AppConstants.NORMAL_USER 
 
		user1.getRoles().add(role);
		
//		UserDto userDtoResponse = modelmapper.map(user1, UserDto.class);
//
//		Set<RoleDto> roleDtos = userDtoResponse.getRoles()
//		        .stream()
//		        .map(role -> modelmapper.map(role, RoleDto.class))
//		        .collect(Collectors.toSet());
//
//		userDtoResponse.setRoles(roleDtos);
		
		
		
		User save = userReprository.save(user1);
	
 
 UserDto map = modelmapper.map(save, UserDto.class);
		
		return map;
	}


	@Override
	public User getUserByEmail(String email) {
	    return userReprository.findByEmail(email)
	            .orElseThrow(() ->
	                    new UsernameNotFoundException("User not found with email: " + email));
	}



 



	 
	
}
