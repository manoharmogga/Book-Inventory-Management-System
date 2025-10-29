package com.cg.bookinventorymanagement.Entities;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="bookauthor")
public class BookAuthor {
	
	@EmbeddedId
	private BookAuthorId id;
	
	public BookAuthorId getId() {
		return id;
	}

	public void setId(BookAuthorId id) {
		this.id = id;
	}
    
	@ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "ISBN", nullable = false, referencedColumnName = "ISBN")
	private Book isbn;
	
	@ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "AuthorID")
	private Author authorId;
	
	@Column(name="PrimaryAuthor", columnDefinition="CHAR(1)")
	private String primaryAuthor;
	@Embeddable
	public static class BookAuthorId implements Serializable{

		@Override
		public int hashCode() {
			return Objects.hash(authorId, isbn);
		}
		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			BookAuthorId other = (BookAuthorId) obj;
			return Objects.equals(authorId, other.authorId) && Objects.equals(isbn, other.isbn);
		}
		
		public String getIsbn() {
			return isbn;
		}
		
		public void setIsbn(String isbn) {
			this.isbn = isbn;
		}
		
		public Integer getAuthorId() {
			return authorId;
		}
		
		public void setAuthorId(Integer authorId) {
			this.authorId = authorId;
		}
		//primarykey columns
		private static final long serialVersionUID = 1L;
		
		private String isbn;
		private Integer authorId;
		
		
	}
	
	public BookAuthor() {
		
	}

	public BookAuthor(Book isbn, Author authorId, String primaryAuthor) {
		super();
		this.isbn = isbn;
		this.authorId = authorId;
		this.primaryAuthor = primaryAuthor;
	}

	public Book getIsbn() {
		return isbn;
	}

	public void setIsbn(Book isbn) {
		this.isbn = isbn;
	}

	public Author getAuthorId() {
		return authorId;
	}

	public void setAuthorId(Author authorId) {
		this.authorId = authorId;
	}

	public String getPrimaryAuthor() {
		return primaryAuthor;
	}

	public void setPrimaryAuthor(String primaryAuthor) {
		this.primaryAuthor = primaryAuthor;
	}

}
