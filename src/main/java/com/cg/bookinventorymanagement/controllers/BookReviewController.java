package com.cg.bookinventorymanagement.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.cg.bookinventorymanagement.Entities.BookReview;
import com.cg.bookinventorymanagement.Exceptions.NotFoundException;
import com.cg.bookinventorymanagement.services.BookReviewService;


@RestController
@RequestMapping("/api/bookreview")
public class BookReviewController {

    @Autowired
    private BookReviewService service;

    @GetMapping
    public ResponseEntity<List<BookReview>> getAllBookReviews() {
        List<BookReview> allReviews = BookReviewService.getAllBookReviews();
        if (!allReviews.isEmpty()) {
            return ResponseEntity.ok(allReviews);
        } else {
            throw new NotFoundException("BookReview list Not Found");
        }
    }

    @GetMapping("/{isbn}")
    public ResponseEntity<BookReview> getBookReview(@PathVariable String isbn) {
        if (isbn == null || isbn.isEmpty()|| !isbn.matches("\\d+")) {
            throw new NotFoundException("You entered null or empty value");
        }

        BookReview bookReview = service.getBookReview(isbn);
        return bookReview != null ?
                ResponseEntity.ok(bookReview) :
                ResponseEntity.notFound().build();
    }

    @PostMapping("/post")
    public ResponseEntity<String> addBookReview(@RequestBody BookReview review) {
        if (review == null ) {
            throw new NotFoundException("You entered null value or empty value");
        }

        BookReview addedBookReview = service.addBookReview(review);
        return addedBookReview != null ?
                ResponseEntity.ok("Added New BookReview data Successfully") :
                ResponseEntity.notFound().build();
    }

    @PutMapping("/update/comments/{isbn}")
    public ResponseEntity<String> updateBookReviewComments(@PathVariable String isbn, @RequestBody BookReview review) {
        if (isbn == null || isbn.isEmpty()|| !isbn.matches("\\d+")||review == null) {
            throw new NotFoundException("You entered null or empty value");
        }

        BookReview updatedReview = service.updateBookReviewComments(isbn, review);
        return updatedReview != null ?
                ResponseEntity.ok("Updated Comments in BookReview Successfully") :
                ResponseEntity.notFound().build();
    }

    @PutMapping("/update/rating/{isbn}")
    public ResponseEntity<String> updateBookReviewRating(@PathVariable String isbn, @RequestBody BookReview review) {
        if (isbn == null || isbn.isEmpty()|| !isbn.matches("\\d+")||review == null) {
            throw new NotFoundException("You entered null or empty value");
        }

        BookReview updatedReview = service.updateBookReviewReviewRating(isbn, review);
        return updatedReview != null ?
                ResponseEntity.ok("Updated Rating in BookReview Successfully") :
                ResponseEntity.notFound().build();
    }
}
