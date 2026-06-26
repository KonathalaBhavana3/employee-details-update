package com.emp.model;

public class UserModel {


	private String email;
	private String password;

	public UserModel( String email,  String password) {
		
		this.email = email;
		this.password = password;
	}


	public String getemail() {
		return email;
	}

	public void setGmail(String email) {
		this.email = email;
	}

	
    public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
}
