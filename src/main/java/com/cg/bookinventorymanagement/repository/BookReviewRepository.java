package com.cg.bookinventorymanagement.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.cg.bookinventorymanagement.Entities.BookReview;
import com.cg.bookinventorymanagement.Entities.BookReviewId;

@Repository
public interface BookReviewRepository extends JpaRepository<BookReview, BookReviewId> {
    @Query("select b from BookReview b where b.book.ISBN=:isbn")
    BookReview findByIsbn(@Param("isbn") String isbn);
}
