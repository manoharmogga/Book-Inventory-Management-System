package com.cg.bookinventorymanagement.Entities;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class BookReviewId implements Serializable {
//	@Column(name="ISBN")
    private Book book;
//	@Column(name="ReviewerID")
    private Reviewer reviewer;

    // Constructors, getters, and setters

    @Override
    public int hashCode() {
        return Objects.hash(book, reviewer);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        BookReviewId other = (BookReviewId) obj;
        return Objects.equals(book, other.book) && Objects.equals(reviewer, other.reviewer);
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

    
}
