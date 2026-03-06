package com.blog.Service.Impl;

import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.blog.Exception.ResourceNotFoundException;
import com.blog.Service.PostService;
import com.blog.entity.Category;
import com.blog.entity.Comment;
import com.blog.entity.Post;
import com.blog.entity.User;
import com.blog.reprository.CategoryReprository;
import com.blog.reprository.CommentReprository;
import com.blog.reprository.PostReprository;
import com.blog.reprository.UserReprository;
import com.blog.payloads.*;



@Service
public class PostServiceImpl implements PostService {

	
	@Autowired
	private PostReprository postReprository;
	
	@Autowired
    private ModelMapper modelMapper;
	
	@Autowired
	private UserReprository userReprository;
	
	@Autowired
	private CategoryReprository categoryReprository;
	
  	
 	
	@Override
	public PostDto createPost(PostDto postDto, Integer userId, Integer categoryId) {

	    User user = userReprository.findById(userId)
	            .orElseThrow(() -> new ResourceNotFoundException("user", "id", userId));

	    Category category = categoryReprository.findById(categoryId)
	            .orElseThrow(() -> new ResourceNotFoundException("category", "id", categoryId));

	    Post post = modelMapper.map(postDto, Post.class);

	    post.setImageName("default.png");
	    post.setAddedDate(new Date());
	    post.setUser(user);
	    post.setCategory(category);

	    Post savedPost = postReprository.save(post);

	    // 🔥 Manual nested mapping (important)
	    PostDto dto = modelMapper.map(savedPost, PostDto.class);
//
//	    dto.setUser(modelMapper.map(savedPost.getUser(), UserDto.class));
//	    dto.setCategory(modelMapper.map(savedPost.getCategory(), CategoryDto.class));

	    return dto;
	}

	@Override
	public PostDto updatePost(PostDto postDto, Integer postId) {
 
		Post posts = postReprository.findById(postId).orElseThrow( ()->new ResourceNotFoundException( "post","id",postId));
		
	Category category = categoryReprository.findById( postDto.getCategory().getCategoryId()).get();
		
		posts.setTitle(postDto.getTitle() );
		posts.setContent(postDto.getContent() );
		posts.setImageName(postDto.getImageName() );
        posts.setCategory(category);
		
 		Post save = postReprository.save(posts);
 		
 		PostDto map = modelMapper.map(save, PostDto.class);

		return map;
	}

	@Override
	public void deletePost(Integer postId) {
		 postReprository.findById(postId);	
	}

	// Get post by postId
	public PostDto getPost(Integer postId) {
	    
		Post posts = postReprository.findById(postId).orElseThrow( ()->new ResourceNotFoundException( "category","id", postId));;
		
		PostDto map = modelMapper.map(posts, PostDto.class);
		
		 // 3. Comments map करें
	    List<CommentDto> commentDtos = posts.getComments().stream()
	        .map(comment -> modelMapper.map(comment, CommentDto.class))
	        .collect(Collectors.toList());

	 // 4. PostDTO में comments set करें
	    map.setComments(commentDtos);

	    return map ;
	}




	//get all post
	@Override
	public PostResponse getAllPost(Integer pageNumber,Integer pageSize,String sortBy,String sortDir) {
//		
//		int pageSize=5;
//		int pageNumber=2;
		
		//Sort sort=null;
		
//		if(sortDir.equalsIgnoreCase("asc"))
//		{
//			sort = Sort.by(sortBy).ascending();
//		}
//		else
//		{
//			sort = Sort.by(sortBy).descending();
//		}
		
	Sort sort=(sortDir.equalsIgnoreCase("asc"))?Sort.by(sortBy).ascending():Sort.by(sortBy).descending();
		
		
		Pageable p=PageRequest.of(pageNumber, pageSize,sort);
		
	   Page<Post> pageposts = postReprository.findAll(p);
	   
	   List<Post> content = pageposts.getContent();

	    List<PostDto> postDtos = content.stream()
	            .map(post -> modelMapper.map(post, PostDto.class))
	            .collect(Collectors.toList());

	    
	    PostResponse postResponse = new PostResponse();
	    
	    postResponse.setContent(postDtos);
	    postResponse.setPageNumber( pageposts.getNumber());
	    postResponse.setPageSize(pageposts.getSize());
	    postResponse.setTotalElement(pageposts.getTotalElements());
	    postResponse.setTotalPages(pageposts.getTotalPages());
	    postResponse.setLastPages(pageposts.isLast());
	    
	    return postResponse;
	}

	//get list of post by category id
	@Override
	public List<PostDto> getPostsByCategory(Integer categoryId) {
 
		
		Category category = categoryReprository.findById(categoryId).orElseThrow( ()->new ResourceNotFoundException( "category","id",categoryId));
			
		List<Post> posts = postReprository.findByCategory(category);
		
		List<PostDto> listCategoryPost = posts.stream()
		        .map(post -> modelMapper.map(post, PostDto.class))
		        .collect(Collectors.toList());
			
	    return listCategoryPost;
		
 	}

	//get list of post by user id

	@Override
	public List<PostDto> getPostsByUser(Integer userId) {
 
        User users = userReprository.findById(userId).orElseThrow( ()->new ResourceNotFoundException( "user","id",userId));
		
		List<Post> postdetail = postReprository.findByUser(users);
		
		List<PostDto> listUserPost = postdetail.stream()
		        .map(post -> modelMapper.map(post, PostDto.class))
		        .collect(Collectors.toList());
		
		return listUserPost;
		
		
 	}

	@Override
	public List<PostDto> SerachPost(String Keyword) {
		
		List<Post> posts = postReprository.findByTitleContaining(Keyword);//single single post object convert into post dto object
		List<PostDto> collect = posts.stream().map((post)->modelMapper.map(post, PostDto.class)).collect( Collectors.toList());
		
		
 		return collect;
	}
 	 

	 



 

}
