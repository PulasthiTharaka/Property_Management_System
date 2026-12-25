package com.pms.admin;

public class Admin {

	private final int id;
	private final String name;
	private final String email;
	private final String nic;
	private final String phone;

	public Admin(int id, String name, String email, String nic, String phone) {
		this.id = id;
		this.name = name;
		this.email = email;
		this.nic = nic;
		this.phone = phone;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}

	public String getNic() {
		return nic;
	}

	public String getPhone() {
		return phone;
	}
}
