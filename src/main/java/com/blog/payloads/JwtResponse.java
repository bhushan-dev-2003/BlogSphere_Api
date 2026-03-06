package com.blog.payloads;

public class JwtResponse {

    private String token;
    private UserDto user;

    public JwtResponse(String token, UserDto user) {
        this.token = token;
        this.user = user;
    }

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public UserDto getUser() {
		return user;
	}

	public void setUser(UserDto user) {
		this.user = user;
	}

	@Override
	public String toString() {
		return "JwtResponse [token=" + token + ", user=" + user + "]";
	}

	public JwtResponse() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    

 }