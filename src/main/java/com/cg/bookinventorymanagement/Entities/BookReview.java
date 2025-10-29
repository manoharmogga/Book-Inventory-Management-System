package com.cg.bookinventorymanagement.Entities;

import jakarta.persistence.*;

@Entity
@IdClass(BookReviewId.class)
public class BookReview {
    @Id
    @ManyToOne
    @JoinColumn(name = "ISBN",nullable = false,referencedColumnName = "ISBN")
    private Book book;

    @Id
    @ManyToOne
    @JoinColumn(name = "ReviewerID",referencedColumnName = "ReviewerID")
    private Reviewer reviewer;

    private Integer rating;
    private String comments;

    
	public BookReview() {
		super();
	}
	public BookReview(Book book, Reviewer reviewer, Integer rating, String comments) {
		super();
		this.book = book;
		this.reviewer = reviewer;
		this.rating = rating;
		this.comments = comments;
	}
	public Book getBook() {
		return book;
	}
	public void setBook(Book book) {
		this.book = book;
	}
	public Reviewer getReviewer() {
		return reviewer;
	}
	public void setReviewer(Reviewer reviewer) {
		this.reviewer = reviewer;
	}
	public Integer getRating() {
		return rating;
	}
	public void setRating(Integer rating) {
		this.rating = rating;
	}
	public String getComments() {
		return comments;
	}
	public void setComments(String comments) {
		this.comments = comments;
	}

    // Getters and Setters
}
