package com.blog.Service;

import java.util.List;

import com.blog.payloads.PostDto;
import com.blog.payloads.PostResponse;

public interface PostService {
	
	//create
	//it is used to send /receive data from postDto class
	
	PostDto createPost(PostDto postDto,Integer userId,Integer categoryId);
	
	//update 
	
	PostDto updatePost(PostDto postDto,Integer postId);
	
	//delte single post
	
	void deletePost(Integer postId);
	
	
	//get single post 
	
	PostDto getPost(Integer postId);
	
	
	//get all post
	
	PostResponse getAllPost(Integer pageNumber,Integer pageSize,String sortBy,String sortDir);
	
	//get all post by category
	
	List<PostDto> getPostsByCategory(Integer categoryId);
	
	
	//get all post by user
	
	List<PostDto> getPostsByUser(Integer userId);
	
	//search posts by keyword
	
	List<PostDto> SerachPost(String Keyword);

 	

}
