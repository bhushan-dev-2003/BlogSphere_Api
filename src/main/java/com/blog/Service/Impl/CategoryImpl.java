package com.blog.Service.Impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.blog.Exception.ResourceNotFoundException;
import com.blog.Service.CategoryService;
import com.blog.entity.Category;
import com.blog.payloads.CategoryDto;
import com.blog.reprository.CategoryReprository;

 
@Service
public class CategoryImpl implements CategoryService {

	@Autowired
	private CategoryReprository categoryReprository;
	
	@Autowired
	private ModelMapper modelMapper;
	
	@Override
	public CategoryDto createCategory(CategoryDto categorydto) {
		
	Category cat = modelMapper.map(categorydto,Category.class );//categorydto are convert into Category 
		
		Category addedcat = categoryReprository.save(cat);//Category object into the database it will category object 
		
		CategoryDto catdto = modelMapper.map(addedcat, CategoryDto.class);//Category convert category dto
		
 		return catdto;
	}

	@Override
	public CategoryDto updateCategory(CategoryDto categorydto, Integer categoryId) {
 
		Category categorydetail = categoryReprository.findById(categoryId).orElseThrow( ()->new ResourceNotFoundException( "user","id",categoryId));
		
		
		categorydetail.setCategoryTitle(categorydto.getCategoryTitle());
		categorydetail.setCategoryDescription(categorydto.getCategoryDescription());
		
		Category save = categoryReprository.save(categorydetail);
 		
		return modelMapper.map(save,CategoryDto.class);
		
 	}

	@Override
	public void deleteCategory(Integer categoryId) {
 
		categoryReprository.deleteById(categoryId);
		
		
		
	}

	@Override
	public CategoryDto getCategoryByid(Integer categoryId) {
		
		Category category = categoryReprository.findById(categoryId).orElseThrow( ()->new ResourceNotFoundException( "user","id",categoryId));
		
 		return modelMapper.map(category, CategoryDto.class);
	}

 

	@Override
	public List<CategoryDto> getallCategoryDetail() {
	    List<Category> categories = categoryReprository.findAll();

	    List<CategoryDto> dtos = categories.stream()
	            .map(category -> modelMapper.map(category, CategoryDto.class))
	            .collect(Collectors.toList());
		
		
 		return dtos;
	}


}
