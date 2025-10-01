package com.rv.a2.model;

public class SignupUser {

	private int userId;
	private String password;
	private String name;
	private String address;
	private String country;
	private int zip;
	private String email;
	private String sex;
	private String languages;
	private String about;
	
	public SignupUser(int userId, String password, String name, String address, String country, int zip, String email,
			String sex, String languages, String about) {
		super();
		this.userId = userId;
		this.password = password;
		this.name = name;
		this.address = address;
		this.country = country;
		this.zip = zip;
		this.email = email;
		this.sex = sex;
		this.languages = languages;
		this.about = about;
	}
	
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public int getZip() {
		return zip;
	}

	public void setZip(int zip) {
		this.zip = zip;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getSex() {
		return sex;
	}
	public void setSex(String sex) {
		this.sex = sex;
	}
	public String getLanguages() {
		return languages;
	}
	public void setLanguages(String languages) {
		this.languages = languages;
	}
	public String getAbout() {
		return about;
	}
	public void setAbout(String about) {
		this.about = about;
	}
	
	
	
}
