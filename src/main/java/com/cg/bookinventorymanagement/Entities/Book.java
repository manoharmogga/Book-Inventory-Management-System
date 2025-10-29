package com.cg.bookinventorymanagement.Entities;

//import java.util.Set;
//
//import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;

@Entity
public class Book {
    @Id
    private String ISBN;
    private String title;
    private String description;
    private Integer category;
    private String edition;

    @ManyToOne
    @JoinColumn(name = "PublisherID")
    private Publisher publisher;

	public Book() {
		super();
	}

	public Book(String iSBN, String title, String description, Integer category, String edition, Publisher publisher) {
		super();
		ISBN = iSBN;
		this.title = title;
		this.description = description;
		this.category = category;
		this.edition = edition;
		this.publisher = publisher;
	}

	public String getISBN() {
		return ISBN;
	}

	public void setISBN(String iSBN) {
		ISBN = iSBN;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Integer getCategory() {
		return category;
	}

	public void setCategory(Integer category) {
		this.category = category;
	}

	public String getEdition() {
		return edition;
	}

	public void setEdition(String edition) {
		this.edition = edition;
	}

	public Publisher getPublisher() {
		return publisher;
	}

	public void setPublisher(Publisher publisher) {
		this.publisher = publisher;
	}
	public Book(String isbn) {
        this.ISBN = isbn;
        // set other fields if needed
    }
    // Getters and Setters
    
}
