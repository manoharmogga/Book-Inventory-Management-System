package com.cg.bookinventorymanagement.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.bookinventorymanagement.Entities.BookCondition;
import com.cg.bookinventorymanagement.repository.BookConditionRepository;

import java.util.List;
import java.util.Optional;

@Service
public class BookConditionServiceImpl implements BookConditionService {

    @Autowired
    private BookConditionRepository bookConditionRepository;

    @Override
    public BookCondition addBookCondition(BookCondition bc) {
        return bookConditionRepository.save(bc);
    }

    @Override
    public BookCondition getBookConditionById(Integer ranks) {
        Optional<BookCondition> findById = bookConditionRepository.findById(ranks);
        return findById.orElse(null);
    }
    
    @Override
    public BookCondition updateBookconditionDescription(Integer ranks, BookCondition bc) {
        Optional<BookCondition> findById = bookConditionRepository.findById(ranks);
        if (findById.isPresent()) {
            BookCondition foundBook = findById.get();
            foundBook.setDescription(bc.getDescription());
            return bookConditionRepository.save(foundBook);
        }
        return null;
    }

    @Override
    public BookCondition updateBookconditionFullDescription(Integer ranks, BookCondition bc) {
        Optional<BookCondition> findById = bookConditionRepository.findById(ranks);
        if (findById.isPresent()) {
            BookCondition foundBook = findById.get();
            foundBook.setFullDescription(bc.getFullDescription());
            return bookConditionRepository.save(foundBook);
        }
        return null;
    }

    @Override
    public BookCondition updateBookconditionPrice(Integer ranks, BookCondition bc) {
        Optional<BookCondition> findById = bookConditionRepository.findById(ranks);
        if (findById.isPresent()) {
            BookCondition foundBook = findById.get();
            foundBook.setPrice(bc.getPrice());
            return bookConditionRepository.save(foundBook);
        }
        return null;
    }

	@Override
	public List<BookCondition> getAllBookConditions() {
		List<BookCondition> findAll = bookConditionRepository.findAll();
		if(findAll!=null) {
		return findAll;
	}		return null;
	}
	public BookCondition getBookConditionByrank(Integer ranks) {
        Optional<BookCondition> findById = bookConditionRepository.findById(ranks);
        return findById.orElse(null);
    }
	public List<BookCondition> getAllBookCondition() {
		List<BookCondition> findAll = bookConditionRepository.findAll();
			if(findAll!=null) {
			return findAll;
		}		
			return null;
	}
	public BookCondition updateBookconditionsPrice(Integer ranks, BookCondition bc) {
        Optional<BookCondition> findById = bookConditionRepository.findById(ranks);
        if (findById.isPresent()) {
            BookCondition foundBook = findById.get();
            foundBook.setPrice(bc.getPrice());
            return bookConditionRepository.save(foundBook);
        }
        return null;
    }
	public BookCondition updateBookconditionsFullDescription(Integer ranks, BookCondition bc) {
        Optional<BookCondition> findById = bookConditionRepository.findById(ranks);
        if (findById.isPresent()) {
            BookCondition foundBook = findById.get();
            foundBook.setFullDescription(bc.getFullDescription());
            return bookConditionRepository.save(foundBook);
        }
        return null;
    }
	public BookCondition updateBookCondition(BookCondition bc) {
        return bookConditionRepository.save(bc);
    }
}
