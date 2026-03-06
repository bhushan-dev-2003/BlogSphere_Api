package com.blog.Controller;

 
 import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
 import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

 import com.blog.Service.Impl.FileServiceImpl;
import com.blog.Service.Impl.PostServiceImpl;
import com.blog.config.AppConstants;
import com.blog.payloads.ApiResponse;
import com.blog.payloads.PostDto;
import com.blog.payloads.PostResponse;

import jakarta.servlet.http.HttpServletResponse;
import lombok.val;
 
@RestController
@RequestMapping("/api")
public class PostController {

    @Autowired
    private PostServiceImpl postServiceImpl;
    
    @Autowired
    private FileServiceImpl fileServiceImpl;
    
    @Value("${project.image}")
    private String path;

    // Create post
    @PostMapping("/users/{userId}/categories/{categoryId}/posts")
    public ResponseEntity<PostDto> createPost(
            @RequestBody PostDto postDto,
            @PathVariable Integer userId,
            @PathVariable Integer categoryId) {

        PostDto createdPost = postServiceImpl.createPost(postDto, userId, categoryId);
        return new ResponseEntity<>(createdPost, HttpStatus.CREATED);
    }

    // Get all posts
    @GetMapping("/posts")
    public ResponseEntity<PostResponse> getAllPosts(@RequestParam(value = "pageNumber",defaultValue = AppConstants.PAGE_NUMBER,required = false) Integer pageNumber,
    		@RequestParam(value = "pageSize",defaultValue = AppConstants.PAGE_SIZE,required = false) Integer Pagesize,
    		@RequestParam(value = "sortby",defaultValue = AppConstants.SORT_BY,required = false) String sortBy,
    		@RequestParam(value = "sortdir",defaultValue = AppConstants.SORT_DIR,required=false) String sortDir)
    
    {
         PostResponse allPost = postServiceImpl.getAllPost(pageNumber, Pagesize,sortBy,sortDir);
        return new ResponseEntity<>(allPost, HttpStatus.OK);
    }

    // Get posts by userid
    @GetMapping("/users/{userId}/posts")
    public ResponseEntity<List<PostDto>> getPostsByUser(@PathVariable Integer userId) {
        List<PostDto> postsByUser = postServiceImpl.getPostsByUser(userId);
        return new ResponseEntity<>(postsByUser, HttpStatus.OK);
    }

    // Get posts by category
    @GetMapping("/categories/{categoryId}/posts")
    public ResponseEntity<List<PostDto>> getPostsByCategory(@PathVariable Integer categoryId) {
        List<PostDto> postsByCategory = postServiceImpl.getPostsByCategory(categoryId);
        return new ResponseEntity<>(postsByCategory, HttpStatus.OK);
    }
    
    
    //get single post by postid
    
     @GetMapping("/posts/{postId}")
    public ResponseEntity<PostDto> getPostById(@PathVariable Integer postId) {

        PostDto post = postServiceImpl.getPost(postId);
        return ResponseEntity.ok(post);
    }
     
     //upadate post
     
     @PutMapping("/posts/{postId}")
     public ResponseEntity<PostDto> updatepost(@PathVariable("postId")Integer postId,@RequestBody PostDto postDto)
     {
    	     PostDto updatePost = postServiceImpl.updatePost(postDto, postId);
		return ResponseEntity.ok(updatePost);
     }
     
     
     //delete by id
     
     @DeleteMapping("/posts/{postId}")
     public ResponseEntity<ApiResponse> deletebyid(
             @PathVariable("postId") Integer postId) {

         postServiceImpl.deletePost(postId);

         return new ResponseEntity<>(
                 new ApiResponse("Post deleted successfully", true),
                 HttpStatus.OK   // ✅ FIXED
         );
     }
     
     //search
     
     @GetMapping("/posts/search/{keyword}")
     public ResponseEntity<List<PostDto>> searchpostbytittle(@PathVariable("keyword") String keyword)
     {
    	 
    	 List<PostDto> serachPost = postServiceImpl.SerachPost(keyword);
		 return new ResponseEntity<List<PostDto>>(serachPost,HttpStatus.OK);
    	 
     }
     
     //upload post image
     
     @PostMapping("/posts/image/upload/{postId}")
     public ResponseEntity<PostDto> uploadpostimage(@RequestParam("image") MultipartFile image,@PathVariable("postId") Integer postId) throws IOException
     {
    	 PostDto post = postServiceImpl.getPost(postId);

    	 String fileName = fileServiceImpl.uploadImage(path, image);
     	 post.setImageName(fileName) ;
    	 
    	 PostDto updatePost = postServiceImpl.updatePost(post, postId);
		 return new ResponseEntity<PostDto>(updatePost,HttpStatus.OK);
    	 
    	 
     }
     
     // method to serve file
     
     @GetMapping(value="/posts/images/{imageName}")
     public void downloadImage(@PathVariable("imageName") String imageName,HttpServletResponse response) throws IOException
     {
    	 
    	InputStream resource = fileServiceImpl.getResource(path, imageName);
    	response.setContentType(MediaType.IMAGE_JPEG_VALUE);
    	StreamUtils.copy(resource,response.getOutputStream());
    	
    	 
     }
     
     
     
}


