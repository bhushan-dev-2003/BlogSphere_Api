package com.blog.Service.Impl;

 
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.blog.Exception.ResourceNotFoundException;
import com.blog.Service.CommentService;
import com.blog.entity.Comment;
import com.blog.entity.Post;
import com.blog.payloads.CommentDto;
import com.blog.reprository.CommentReprository;
import com.blog.reprository.PostReprository;

@Service
public class CommentServiceImpl implements CommentService {

	@Autowired
	private CommentReprository commentReprository;
	
	@Autowired
	private PostReprository postReprository;
	
	@Autowired
	private ModelMapper modelMapper;
	
	//create 
	@Override
	public CommentDto createComment(CommentDto commentDto, Integer postId) {
 
		Post posts = postReprository.findById(postId).orElseThrow(() -> 
        new ResourceNotFoundException("Post", "id", postId));;
		
        //MAP DTO -> ENTITY
       Comment comment = modelMapper.map(commentDto, Comment.class);
       
       comment.setPost(posts);
       
       Comment savecomment = commentReprository.save(comment);
         
        CommentDto map = modelMapper.map(savecomment, CommentDto.class);
        return map;
	}

	@Override
	public void deleteComment(Integer commentId) {
		Comment com = commentReprository.findById(commentId).orElseThrow(() -> 
        new ResourceNotFoundException("Comment", "id", commentId));
		
		
		commentReprository.delete(com);		
	}

	@Override
	public List<CommentDto> getComment() {
		
		
		List<Comment> allcomments = commentReprository.findAll();
		
		List<CommentDto> collect = allcomments.stream()
		           .map(comment -> modelMapper.map(comment, CommentDto.class))
		           .collect(Collectors.toList());

		
 		return collect;
	}

	 

}
