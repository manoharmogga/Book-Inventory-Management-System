package com.cg.bookinventorymanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cg.bookinventorymanagement.Entities.BookCondition;



@Repository
public interface BookConditionRepository extends JpaRepository<BookCondition, Integer> {
    BookCondition findByRanks(int ranks);
}
