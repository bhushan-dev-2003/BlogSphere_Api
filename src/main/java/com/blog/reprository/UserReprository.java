package com.blog.reprository;

 
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blog.entity.User;

public interface UserReprository extends JpaRepository<User, Integer> {

	//email as a username tread 
	//imp
	Optional<User> findByEmail(String email);
	
}
