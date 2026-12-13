package com.soft.entity;

public class Student {
	private int id ;
	private String name ;
	private String gender ;
	private String address ;
	
	public Student () {}
	
//	public Student (String name, String gender, String address) {
//		this.name = name ;
//		this.gender = gender ;
//		this.address = address ;
//	}
	
	public void setId(int id) {
		this.id = id ;
	}
	public int getId() {
		return id ;
	}
	
	public void setName(String name) {
		this.name = name ;
	}
	public String getName() {
		return name ;
	}
	
	public void setGender(String gender) {
		this.gender = gender ;
	}
	public String getGender() {
		return gender ;
	}
	public void setAddress(String address) {
		this.address = address ;
	}
	public String getAddress() {
		return address ;
	}
	
	public String toString() {
		return "\nStudent Info :- \n"
				+ "Id : "+id+"\n"
				+ "Name : "+name+"\n"
				+ "Gender : "+gender+"\n"
				+ "Address : "+address+"\n";
	}
	
}
