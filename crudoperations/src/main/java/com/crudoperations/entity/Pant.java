package com.crudoperations.entity;

import java.util.List;

import jakarta.persistence.*;

@Entity
public class Pant {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	private String pantName;
	
	@ManyToMany(mappedBy = "pants" , fetch =FetchType.LAZY)
	private List<Shirt> shirts;

	public List<Shirt> getShirts() {
		return shirts;
	}

	public void setShirts(List<Shirt> shirts) {
		this.shirts = shirts;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getPantName() {
		return pantName;
	}

	public void setPantName(String pantName) {
		this.pantName = pantName;
	}
	
	

}
