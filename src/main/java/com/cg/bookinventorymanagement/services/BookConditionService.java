package com.cg.bookinventorymanagement.services;


import java.util.List;

import com.cg.bookinventorymanagement.Entities.BookCondition;


public interface BookConditionService {

	BookCondition addBookCondition(BookCondition bc);

	BookCondition getBookConditionById(Integer ranks);

	BookCondition updateBookconditionDescription(Integer ranks,BookCondition bc) ;

	BookCondition updateBookconditionFullDescription(Integer ranks, BookCondition bc);

	BookCondition updateBookconditionPrice(Integer ranks, BookCondition bc);

	List<BookCondition> getAllBookConditions();

	static BookCondition getBookConditionByrank(Integer ranks) {
		// TODO Auto-generated method stub
		return null;
	}

	static List<BookCondition> getAllBookCondition() {
		// TODO Auto-generated method stub
		return null;
	}

	static BookCondition updateBookconditionsPrice(Integer ranks, BookCondition bookCondition) {
		// TODO Auto-generated method stub
		return null;
	}

	static BookCondition updateBookconditionsFullDescription(Integer ranks, BookCondition bookCondition) {
		// TODO Auto-generated method stub
		return null;
	}

	static BookCondition updateBookConditions(BookCondition bookCondition) {
		// TODO Auto-generated method stub
		return null;
	}

}

