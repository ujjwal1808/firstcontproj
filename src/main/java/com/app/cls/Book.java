package com.app.cls;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="book")
public class Book {
	@Id
	private int id;
	private String name;
	private String auth;
	private String pub;
	
	public Book() {
		// TODO Auto-generated constructor stub
	}
	
	

	public Book(int id, String name, String auth, String pub) {
		super();
		this.id = id;
		this.name = name;
		this.auth = auth;
		this.pub = pub;
	}



	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAuth() {
		return auth;
	}

	public void setAuth(String auth) {
		this.auth = auth;
	}

	public String getPub() {
		return pub;
	}

	public void setPub(String pub) {
		this.pub = pub;
	}



	@Override
	public String toString() {
		return "\n{ \n id: "+id + " , \n name:" + name + ", \n auth: " + auth + ", \n pub: " + pub+ "\n}" ;
	}
	
	
	
}
