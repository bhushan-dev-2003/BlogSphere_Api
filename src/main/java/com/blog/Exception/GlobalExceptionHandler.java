package com.blog.Exception;

 import java.io.ObjectInputStream.GetField;

 import java.util.HashMap;
import java.util.Map;

import org.jspecify.annotations.Nullable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.blog.payloads.ApiResponse;

@RestControllerAdvice // this exception handler class (anotion) handle all the exception in our application 
public class GlobalExceptionHandler {
	
	
	private static final String FieldError = null;

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ApiResponse> resourcesNotExceptionHandler(ResourceNotFoundException ex)
	{
		
		String message = ex.getMessage();
	  	
		ApiResponse apiResponse = new ApiResponse(message,false);
		
		
		return new ResponseEntity<ApiResponse>(apiResponse,HttpStatus.NOT_FOUND);
		
		
	}
	
	   @ExceptionHandler(MethodArgumentNotValidException.class)
	    public ResponseEntity<Map<String, String>> handleValidation(
	            MethodArgumentNotValidException ex) {

	        Map<String, String> errors = new HashMap<>();

	        ex.getBindingResult().getFieldErrors()
	                .forEach(error ->
	                        errors.put(error.getField(), error.getDefaultMessage())
	                );

	        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
	    }
	
	   @ExceptionHandler(BadCredentialsException.class)
	   public ResponseEntity<?> handleBadCredentials(BadCredentialsException ex) {
	       return ResponseEntity
	               .status(HttpStatus.UNAUTHORIZED)
	               .body(new ApiResponse("Invalid Username or Password !!", false));
	   }
}
