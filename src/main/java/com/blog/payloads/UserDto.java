package com.blog.payloads;

import java.util.HashSet;
import java.util.Set;

import org.hibernate.validator.constraints.UniqueElements;

import com.blog.entity.Role;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

//simple data tranfer class
 
public class UserDto {
	
	
    private Integer id;   // ✅ Changed
    
    @NotEmpty
    @Size(min = 4,message = "name must be min 4 character")
	private String name;
    
    @Email(message = "email is not validate")
 	@NotEmpty(message = "email is required ")
     private String email;
    
    @NotBlank(message = "Password must not be empty")
    @Size(min = 3, max = 10, message = "Password must be between 3 to 10 characters")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;
    
 	private String about;
    
    
    private Set<RoleDto> roles=new HashSet<>();
    
    
	public Set<RoleDto> getRoles() {
		return roles;
	}
	public void setRoles(Set<RoleDto> roles) {
		this.roles = roles;
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
		public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
 	public String getPassword() {
		return password;
	}
 	public void setPassword(String password) {
		this.password = password;
	}
	public String getAbout() {
		return about;
	}
	public void setAbout(String about) {
		this.about = about;
	}
	@Override
	public String toString() {
		return "UserDto [id=" + id + ", name=" + name + ", email=" + email + ", password=" + password + ", about="
				+ about + "]";
	}
	 
	public UserDto(Integer id, @NotEmpty @Size(min = 4, message = "name must be min 4 character") String name,
			@Email(message = "email is not validate") String email,
			@NotEmpty @Size(min = 3, max = 10, message = "password must be between 3 to 10 character") String password,
			@NotEmpty String about) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.password = password;
		this.about = about;
 	}
	public UserDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	

	
	
	
}
