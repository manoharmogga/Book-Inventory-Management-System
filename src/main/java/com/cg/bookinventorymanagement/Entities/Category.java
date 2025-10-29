package com.cg.bookinventorymanagement.Entities;


import jakarta.persistence.*;


@Entity
public class Category {
    @Id
    private int catID;
    private String catDescription;
    
	public Category() {
		super();
	}
	public Category(int catID, String catDescription) {
		super();
		this.catID = catID;
		this.catDescription = catDescription;
	}
	public int getCatID() {
		return catID;
	}
	public void setCatID(int catID) {
		this.catID = catID;
	}
	public String getCatDescription() {
		return catDescription;
	}
	public void setCatDescription(String catDescription) {
		this.catDescription = catDescription;
	}

    // Getters and Setters
}