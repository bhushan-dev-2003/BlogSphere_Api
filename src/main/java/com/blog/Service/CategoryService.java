package com.blog.Service;

import java.util.List;

import com.blog.payloads.CategoryDto;

public interface CategoryService {
	
	
	//create
	
	CategoryDto createCategory(CategoryDto categorydto );
	
	//update
	
	CategoryDto updateCategory(CategoryDto categorydto,Integer categoryId);
	
	//delete
	
	void deleteCategory(Integer categoryId);
	
	//get
	
	CategoryDto getCategoryByid(Integer categoryId);
	
	//getall
	
	List<CategoryDto> getallCategoryDetail();
	
	
	
	

}
