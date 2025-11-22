package com.crudoperations.entity;

import java.util.List;

import jakarta.persistence.*;

@Entity
public class Book {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	private String bookName;
	
	
	@ManyToMany
			@JoinTable(
					name = "pensBooks",
					joinColumns = @JoinColumn(name = "books_id"),
					inverseJoinColumns = @JoinColumn(name = "pens_id")
					
					)
			
			
	private List<Pen> pens;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getBookName() {
		return bookName;
	}

	public void setBookName(String bookName) {
		this.bookName = bookName;
	}
	
	

}
