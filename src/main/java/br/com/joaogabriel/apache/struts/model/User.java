package br.com.joaogabriel.apache.struts.model;

public class User {
	
	private String name;
	private String username;
	private String mail;
	
	public User() {}
	
	public User(String name, String username, String mail) {
		this.name = name; 
		this.username = username; 
		this.mail = mail;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getMail() {
		return mail;
	}

	public void setMail(String mail) {
		this.mail = mail;
	}
	
	
	
	
}
