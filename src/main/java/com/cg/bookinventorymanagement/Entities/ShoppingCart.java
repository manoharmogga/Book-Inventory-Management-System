package com.cg.bookinventorymanagement.Entities;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "shoppingcart")
public class ShoppingCart {

    @EmbeddedId
    private ShoppingCartId id;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "UserId", referencedColumnName = "UserId", insertable = false, updatable = false)
    private User user;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "ISBN", referencedColumnName = "ISBN")
    private Book book;

    @Embeddable
    public static class ShoppingCartId implements Serializable {

        private static final long serialVersionUID = 5367276294142062680L;

        private String isbn; // Corrected field name from "isbn" to "isbn"
        private Integer userId;

        @Override
        public int hashCode() {
            return Objects.hash(isbn, userId);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj)
                return true;
            if (obj == null || getClass() != obj.getClass())
                return false;
            ShoppingCartId other = (ShoppingCartId) obj;
            return Objects.equals(isbn, other.isbn) && Objects.equals(userId, other.userId);
        }

        public String getIsbn() { // Corrected method name from "getBook" to "getIsbn"
            return isbn;
        }

        public void setIsbn(String isbn) { // Corrected method name from "setBook" to "setIsbn"
            this.isbn = isbn;
        }

        public Integer getUserId() {
            return userId;
        }

        public void setUserId(Integer userId) {
            this.userId = userId;
        }
    }
    
}

//
//    public ShoppingCart(int userId, Book book) {
//        super();
//        this.user = new User();
//        this.user.setId(userId);
//        this.book = book;
//        this.id = new ShoppingCartId();
//        this.id.setBook(book.getISBN()); // Assuming Book class has a getISBN() method
//        this.id.setUserId(userId);
//    }

   
