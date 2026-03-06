package com.blog.Controller;

import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.blog.Service.UserService;
import com.blog.entity.User;
import com.blog.payloads.JwtRequest;
import com.blog.payloads.JwtResponse;
import com.blog.payloads.UserDto;
import com.blog.security.JwtHelper;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {


    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    private AuthenticationManager manager;
    
    @Autowired
    private UserService userService;
       
    @Autowired
    private ModelMapper modelMapper;


    @Autowired
    private JwtHelper helper;

    private Logger logger = LoggerFactory.getLogger(AuthController.class);


    @PostMapping("/login")
    public ResponseEntity<JwtResponse> login(@Valid @RequestBody JwtRequest request) {

        // 1️⃣ Authenticate user
        authenticate(request.getEmail(), request.getPassword());

        // 2️⃣ Load user details
        UserDetails userDetails =
                userDetailsService.loadUserByUsername(request.getEmail());

        // 3️⃣ Generate JWT
        String token = helper.generateToken(userDetails);

        // 4️⃣ Get full User entity from DB
        User user = userService.getUserByEmail(request.getEmail());

        // 5️⃣ Convert to DTO
        UserDto userDto = modelMapper.map(user, UserDto.class);

        // 6️⃣ Create response
        JwtResponse response = new JwtResponse(token, userDto);

        return ResponseEntity.ok(response);
    }

    private void authenticate(String email, String password) {

        UsernamePasswordAuthenticationToken authToken =
                new UsernamePasswordAuthenticationToken(email, password);

        try {
            manager.authenticate(authToken);

        } catch (BadCredentialsException ex) {
            throw new BadCredentialsException("Invalid Username or Password !!");
        }
    }
 

    //create register handler method 
    
    @PostMapping("/register")
    public ResponseEntity<UserDto> registerCreateUser(@Valid  @RequestBody UserDto userDto)
    {
    	
    	UserDto registerCreateUser = userService.registerCreateUser(userDto);
    	
		return new ResponseEntity<UserDto>(registerCreateUser,HttpStatus.CREATED);
    	
    	
    }
    
    
    
    
    
	
	
	
	
	
}
