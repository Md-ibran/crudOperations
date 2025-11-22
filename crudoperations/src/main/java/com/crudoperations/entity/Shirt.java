package com.crudoperations.entity;

import java.util.List;

import jakarta.persistence.*;

@Entity
public class Shirt {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	private String shirtName;
	
	@ManyToMany (cascade = CascadeType.ALL)
	@JoinTable(
			name = "shirt_pants",
			joinColumns= @JoinColumn(name = "shirt-id"),
			inverseJoinColumns = @JoinColumn(name = "pants_id")
			)
	private List<Pant>  pants;

	public List<Pant> getPants() {
		return pants;
	}

	public void setPants(List<Pant> pants) {
		this.pants = pants;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getShirtName() {
		return shirtName;
	}

	public void setShirtName(String shirtName) {
		this.shirtName = shirtName;
	}
	
	
	
	

}
