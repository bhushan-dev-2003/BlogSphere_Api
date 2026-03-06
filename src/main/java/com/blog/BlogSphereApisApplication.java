package com.blog;

 import java.lang.classfile.CodeBuilder.CatchBuilder;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.blog.config.AppConstants;
import com.blog.entity.Role;
import com.blog.reprository.RoleReprository;

 
 @SpringBootApplication
public class BlogSphereApisApplication implements CommandLineRunner{
	 
	 @Autowired
	 private RoleReprository roleReprository;
	
	public static void main(String[] args) {
		SpringApplication.run(BlogSphereApisApplication.class, args);
		 
		
  	}


    @Bean
    ModelMapper modelMapper() {
        return new ModelMapper();
    }


	@Override
	public void run(String... args) throws Exception {
 
		
		try {
			  Role role = new Role();
 			  role.setId( AppConstants.ADMIN_USER);
			  role.setName( "ADMIN_USER");
			  
			  Role role2  =new Role();
			  role2.setId(AppConstants.NORMAL_USER);
			  role2.setName( "NORMAL_USER");
			  
			  List<Role> roles = List.of(role,role2);
			  
			  List<Role> result = roleReprository.saveAll( roles);
			
			  result.forEach( (r)->{
			  System.out.println(r.getName());
			
			  });
			
			
			
			
			
			
		} catch (Exception e) {
 
			System.out.println(e.getMessage());
		
		}
	}
    
   
    
    


 
   
}
