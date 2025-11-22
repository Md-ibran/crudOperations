package com.crudoperations.entity;

import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "Stops")
public class Stop {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	
	private String stopName;
	
	@ManyToMany(mappedBy = "stops" , fetch = FetchType.LAZY)
	private List<Bus> buses;


	public long getId() {
		return id;
	}


	public void setId(long id) {
		this.id = id;
	}


	public String getStopName() {
		return stopName;
	}


	public void setStopName(String stopName) {
		this.stopName = stopName;
	}


	
	
	

}
