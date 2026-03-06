package com.blog.Controller;

import java.util.List;

 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.blog.Service.UserService;
import com.blog.payloads.ApiResponse;
import com.blog.payloads.UserDto;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {
	
	@Autowired
	private UserService userService;
	
	
	//POST - create user
	
	//PUT - update User
	
	//DELETE - delete user
	
	//GEt - user get
	
	@PostMapping("/")
	public ResponseEntity<UserDto> createUSer(@Valid @RequestBody UserDto userdto)
	{
		UserDto createuserdtos = userService.createUser(userdto);
		
		return new ResponseEntity<>(createuserdtos,HttpStatus.CREATED);
	}
	
	@PutMapping("/{userId}")
	public ResponseEntity<UserDto> updateuser(@RequestBody UserDto userDto,@PathVariable("userId") Integer useId)
	{
		
		UserDto updateUser = userService.updateUser(userDto, useId);
		
		return ResponseEntity.ok(updateUser);
	}
	
	
	@DeleteMapping("/{userId}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<?> deleteuser(@PathVariable("userId") Integer userId)
	{
		userService.deleteuserbyid(userId);
		return new ResponseEntity( new ApiResponse("User deleted Success",true),HttpStatus.OK);
		
	}
	
	@GetMapping("/{userId}")
	public ResponseEntity<UserDto> getuser(@PathVariable("userId") Integer userId)
	{
		
		UserDto userbyid = userService.getUserbyid(userId);
		return ResponseEntity.ok(userbyid) ;
		
		
	}

	@GetMapping("/")
 
	public ResponseEntity<List<UserDto>> getuser()
	{
		
		List<UserDto> getallUser = userService.getallUser();
		return ResponseEntity.ok(getallUser);
		 
		
		
	}
	
	
}
