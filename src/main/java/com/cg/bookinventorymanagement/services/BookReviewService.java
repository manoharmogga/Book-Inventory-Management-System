package com.cg.bookinventorymanagement.services;

import com.cg.bookinventorymanagement.Entities.BookReview;

import java.util.List;

public interface BookReviewService {

    BookReview addBookReview(BookReview review);

    BookReview getBookReview(String isbn);

    BookReview updateBookReviewComments(String isbn, BookReview review);

    BookReview updateBookReviewReviewRating(String isbn, BookReview review);

    static List<BookReview> getAllBookReviews() {
		// TODO Auto-generated method stub
		return null;
	}

}