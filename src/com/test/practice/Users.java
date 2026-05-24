package com.test.practice;

public class Users {

	int id;

	String name;

	String userId;

	String warehouse;

	String email;
	
	

	public Users() {
		// TODO Auto-generated constructor stub
	}

	public Users(int id, String name, String userId, int warehouse, String email) {
		super();
		this.id = id;
		this.name = name;
		this.userId = userId;
		this.warehouse = Integer.toString(warehouse);
		this.email = email;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getUserId() {
		return userId;
	}

	public String getWarehouse() {
		return warehouse;
	}

	public String getEmail() {
		return email;
	}
}
