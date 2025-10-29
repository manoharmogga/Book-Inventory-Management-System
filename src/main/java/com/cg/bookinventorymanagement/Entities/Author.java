package com.cg.bookinventorymanagement.Entities;

import jakarta.persistence.*;

import java.util.Set;

@Entity
@Table(name = "author")
public class Author {
 
    @Id
    @Column(name = "authorID")
    private int id;

    @Column(name = "LastName", length = 50, nullable = false)
    private String lastName;

    @Column(name = "FirstName", length = 50, nullable = false)
    private String firstName;

    @Column(name = "Photo", length = 1)
    private String photo;

    @OneToMany(mappedBy = "authorId")
    private Set<BookAuthor> bookAuthor;

    public Author() {
    }

    public Author(int id, String lastName, String firstName, String photo) {
        this.id = id;
        this.lastName = lastName;
        this.firstName = firstName;
        this.photo = photo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public Set<BookAuthor> getBookAuthor() {
        return bookAuthor;
    }

    public void setBookAuthor(Set<BookAuthor> bookAuthor) {
        this.bookAuthor = bookAuthor;
    }
}
