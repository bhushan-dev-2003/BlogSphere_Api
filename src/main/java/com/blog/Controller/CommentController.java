
package com.blog.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.blog.Service.Impl.CommentServiceImpl;
 import com.blog.payloads.ApiResponse;
import com.blog.payloads.CommentDto;

@RestController
@RequestMapping("/api/comments")
public class CommentController {
	
	@Autowired
	private CommentServiceImpl commentServiceImpl;
	
	
	//create 
	
	@PostMapping("/posts/{postId}")
	public ResponseEntity<CommentDto> createComment(@RequestBody CommentDto comments,@PathVariable("postId") Integer postId)
	{
		
		CommentDto comment = commentServiceImpl.createComment(comments, postId);
		return new ResponseEntity<CommentDto>(comment,HttpStatus.CREATED);
	}
	
	//delete
	
	@DeleteMapping("/{commentId}")
	public ResponseEntity<ApiResponse> deleteComment(@PathVariable("commentId") Integer commentId)
	{
		
		commentServiceImpl.deleteComment(commentId);
		return new ResponseEntity<>(new ApiResponse("comment delete succesfully",true),HttpStatus.CREATED);
	}
	
	//get 
	
	@GetMapping("/")
	public ResponseEntity<List<CommentDto>> getallComment()
	{
		List<CommentDto> comment = commentServiceImpl.getComment();
		return  ResponseEntity.ok(comment);
		
 		
		
	}

}
