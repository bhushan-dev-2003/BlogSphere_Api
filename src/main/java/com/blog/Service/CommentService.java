package com.blog.Service;

import java.util.List;

import com.blog.payloads.CommentDto;

public interface CommentService {
	
	
	//create
	
	CommentDto createComment (CommentDto comments,Integer postId);
	
	//update 
	
	//delete
	
	void deleteComment(Integer commentId);
	
	
	//get
	
	List<CommentDto> getComment();

}
