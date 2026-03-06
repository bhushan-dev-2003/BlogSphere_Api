package com.blog.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.blog.Service.CategoryService;
import com.blog.payloads.ApiResponse;
import com.blog.payloads.CategoryDto;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/category")
public class CategoryController {
	
	@Autowired
	private CategoryService categoryService;
	//create category //post
	//update //put
	//delete//delete
	//get//get
	
	@PostMapping("/")
	public ResponseEntity<CategoryDto> createCategory(@Valid  @RequestBody CategoryDto CategoryDto)
	{
		
		CategoryDto category = categoryService.createCategory(CategoryDto);
		
		return  new ResponseEntity<CategoryDto>(category,HttpStatus.CREATED);
		
		
	}
	
	@PutMapping("/{categoryId}")
	public ResponseEntity<CategoryDto> updateCategory(@Valid @RequestBody CategoryDto CategoryDto,@PathVariable("categoryId") Integer catgoryID)
	{
		
		CategoryDto updateCategory = categoryService.updateCategory(CategoryDto, catgoryID);
		
		return new ResponseEntity<CategoryDto>(updateCategory,HttpStatus.OK);
		
	}
	
	@DeleteMapping("/{categoryId}")
	public ResponseEntity<?> deleteCategory( @PathVariable("categoryId")  Integer categoryId)
	{
		
		categoryService.deleteCategory(categoryId);
		
		return new ResponseEntity<>(new ApiResponse("category deleted Success",true),HttpStatus.OK);
			
	}
	
	@GetMapping("/{categoryId}")
	public ResponseEntity<CategoryDto> getcategory( @PathVariable Integer categoryId)
	{
		CategoryDto categoryByid = categoryService.getCategoryByid(categoryId);
		
		return new ResponseEntity<CategoryDto>(categoryByid,HttpStatus.OK);
		
		
	}
	 
	
	@GetMapping("/")
	public ResponseEntity<List<CategoryDto>> getallcategory()
	{
	List<CategoryDto> getallCategoryDetail = categoryService.getallCategoryDetail();
	
	
	return ResponseEntity.ok(getallCategoryDetail);
		
 		
		
	}
	

}
