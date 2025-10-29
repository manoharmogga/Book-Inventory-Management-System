package com.cg.bookinventorymanagement.Entities;



import jakarta.persistence.*;

@Entity
public class Inventory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int inventoryID;

    @ManyToOne
    @JoinColumn(name = "ISBN")
    private Book book;

    @ManyToOne
    @JoinColumn(name = "Ranks")
    private BookCondition bookCondition;

    private boolean purchased;

	public Inventory() {
		super();
	}

	public Inventory(int inventoryID, Book book, BookCondition bookCondition, boolean purchased) {
		super();
		this.inventoryID = inventoryID;
		this.book = book;
		this.bookCondition = bookCondition;
		this.purchased = purchased;
	}

	public int getInventoryID() {
		return inventoryID;
	}

	public void setInventoryID(int inventoryID) {
		this.inventoryID = inventoryID;
	}

	public Book getBook() {
		return book;
	}

	public void setBook(Book book) {
		this.book = book;
	}

	public BookCondition getBookCondition() {
		return bookCondition;
	}

	public void setBookCondition(BookCondition bookCondition) {
		this.bookCondition = bookCondition;
	}

	public boolean getPurchased() {
		return purchased;
	}

	public void setPurchased(boolean purchased) {
		this.purchased = purchased;
	}

	

    // Getters and Setters

}
