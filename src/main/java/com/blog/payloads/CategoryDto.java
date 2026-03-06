package com.blog.payloads;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public class CategoryDto {

	
         private Integer categoryId;
	
         @NotEmpty(message = "Tittle must not be empty")
         @Size(min = 4,message = "min size of category is 4")
 	    private String  categoryTitle;
	
         @NotEmpty
         @Size(max=100,message = "max size of category is 10")
 	     private String categoryDescription;
 	      

		  public Integer getCategoryId() {
			  return categoryId;
		  }

		  public void setCategoryId(Integer categoryId) {
			  this.categoryId = categoryId;
		  }

		  public String getCategoryTitle() {
			  return categoryTitle;
		  }

		  public void setCategoryTitle(String categoryTitle) {
			  this.categoryTitle = categoryTitle;
		  }

		  public String getCategoryDescription() {
			  return categoryDescription;
		  }

		  public void setCategoryDescription(String categoryDescription) {
			  this.categoryDescription = categoryDescription;
		  }

		  public CategoryDto() {
			super();
			// TODO Auto-generated constructor stub
		  }

		  public CategoryDto(Integer categoryId, String categoryTitle, String categoryDescription) {
			super();
			this.categoryId = categoryId;
			this.categoryTitle = categoryTitle;
			this.categoryDescription = categoryDescription;
		  }

		  @Override
		  public String toString() {
			return "CategoryDto [categoryId=" + categoryId + ", categoryTitle=" + categoryTitle
					+ ", categoryDescription=" + categoryDescription + "]";
		  }
 	      
 	      
 	      
 	      
}
