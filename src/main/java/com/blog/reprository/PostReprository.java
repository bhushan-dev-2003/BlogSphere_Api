package com.blog.reprository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blog.entity.Category;
import com.blog.entity.Post;
import com.blog.entity.User;

public  interface PostReprository extends JpaRepository< Post, Integer> {

	//custom finder method
	
	List<Post> findByUser(User user);
	
	List<Post> findByCategory(Category category);
	
	//search post
	List<Post> findByTitleContaining(String title);

	
	
}
