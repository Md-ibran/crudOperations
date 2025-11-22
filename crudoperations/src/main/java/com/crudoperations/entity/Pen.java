package com.crudoperations.entity;

import java.util.List;

import jakarta.persistence.*;

@Entity
public class Pen {
	
	@Id
	@GeneratedValue(strategy =  GenerationType.IDENTITY)
	private long id;
	
	private String penName;
	
	@ManyToMany(mappedBy = "pens")
	private List<Book> books;
	

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getPenName() {
		return penName;
	}

	public void setPenName(String penName) {
		this.penName = penName;
	}
	
	

}
