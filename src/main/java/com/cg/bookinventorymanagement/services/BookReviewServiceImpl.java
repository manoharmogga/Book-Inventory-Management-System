package com.cg.bookinventorymanagement.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.bookinventorymanagement.Entities.BookReview;
import com.cg.bookinventorymanagement.repository.BookReviewRepository;

import java.util.List;

@Service
public class BookReviewServiceImpl implements BookReviewService {

    @Autowired
    private BookReviewRepository repository;

    @Override
    public BookReview addBookReview(BookReview review) {
        return repository.save(review);
    }

    @Override
    public BookReview getBookReview(String isbn) {
        return repository.findByIsbn(isbn);
    }

    @Override
    public BookReview updateBookReviewComments(String isbn, BookReview review) {
        BookReview existingReview = repository.findByIsbn(isbn);
        if (existingReview != null) {
            existingReview.setComments(review.getComments());
            return repository.save(existingReview);
        }
        return null;
    }

    @Override
    public BookReview updateBookReviewReviewRating(String isbn, BookReview review) {
        BookReview existingReview = repository.findByIsbn(isbn);
        if (existingReview != null) {
            existingReview.setRating(review.getRating());
            return repository.save(existingReview);
        }
        return null;
    }

    public List<BookReview> getAllBookReviews() {
        return repository.findAll();
    }
}
