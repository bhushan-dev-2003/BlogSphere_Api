package com.blog.Exception;

public class ResourceNotFoundException extends RuntimeException {
	
	String resourceName;
	String fieldName;
	long fieildvalue;
	
	public ResourceNotFoundException(String resourceName, String fieldName, long fieildvalue) {
		super(String.format("%s not found with %s : %s",resourceName,fieldName,fieildvalue));
		this.resourceName = resourceName;
		this.fieldName = fieldName;
		this.fieildvalue = fieildvalue;
	}
	public String getResourceName() {
		return resourceName;
	}
	public void setResourceName(String resourceName) {
		this.resourceName = resourceName;
	}
	public String getFieldName() {
		return fieldName;
	}
	public void setFieldName(String fieldName) {
		this.fieldName = fieldName;
	}
	public long getFieildvalue() {
		return fieildvalue;
	}
	public void setFieildvalue(long fieildvalue) {
		this.fieildvalue = fieildvalue;
	}
	
	
	
	
	
	
	

}
