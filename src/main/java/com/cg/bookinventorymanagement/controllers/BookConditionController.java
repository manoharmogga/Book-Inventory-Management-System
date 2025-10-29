package com.cg.bookinventorymanagement.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.cg.bookinventorymanagement.Entities.BookCondition;
import com.cg.bookinventorymanagement.Exceptions.NotFoundException;
import com.cg.bookinventorymanagement.services.BookConditionService;



@RestController
@RequestMapping("/api/bookcondition")
public class BookConditionController {

    @Autowired
    private BookConditionService bookConditionService;
    
    @GetMapping
    public ResponseEntity<List<BookCondition>> getAllBookConditions() {
        List<BookCondition> allBooks = bookConditionService.getAllBookConditions();
        if (allBooks != null && !allBooks.isEmpty()) {
            return ResponseEntity.ok(allBooks);
        } else {
            throw new NotFoundException("BookCondition list Not Found\n\n"+allBooks);
        }
    }
        
    @GetMapping("/{ranks}")
    public  ResponseEntity<BookCondition> getBookConditionByRank(@PathVariable("ranks") Integer ranks) {
        BookCondition bookConditionById = bookConditionService.getBookConditionById(ranks);
        if (ranks < 0) {
            throw new NotFoundException("You entered negative number.");
        }
        if (bookConditionById != null) {
            return new ResponseEntity<>(bookConditionById, HttpStatus.OK);
        } else {
            throw new NotFoundException("BookCondition Not Found");
        }    
    }
    

    @PostMapping("/post")
    public ResponseEntity<String> postBookCondition(@RequestBody BookCondition bookCondition) {
        if (bookCondition == null ) {
            return ResponseEntity.badRequest().body("You entered null value or empty value");
        }

        BookCondition addedBookCondition = bookConditionService.addBookCondition(bookCondition);
        return addedBookCondition != null ?
                ResponseEntity.ok("Added New BookCondition data Successfully") :
                ResponseEntity.notFound().build();
    }

    @PutMapping("/update/description/{ranks}")
    public ResponseEntity<String> updateBookConditionDescription(@PathVariable("ranks") Integer ranks, @RequestBody BookCondition bookCondition) {
        if (ranks < 0) {
            return ResponseEntity.badRequest().body("You entered a wrong number");
        }

        BookCondition updatedBookCondition = bookConditionService.updateBookconditionDescription(ranks, bookCondition);
        return updatedBookCondition != null ?
                ResponseEntity.ok("We updated Description in BookCondition Successfully") :
                ResponseEntity.notFound().build();
    }

    @PutMapping("/update/fullDescription/{ranks}")
    public ResponseEntity<String> updateBookConditionFullDescription(@PathVariable("ranks") Integer ranks, @RequestBody BookCondition bookCondition) {
        if (ranks < 0) {
            return ResponseEntity.badRequest().body("You entered a wrong number");
        }else {

        BookCondition updatedBookCondition = bookConditionService.updateBookconditionFullDescription(ranks, bookCondition);
        return updatedBookCondition != null ?
                ResponseEntity.ok("We updated Fulldescription BookCondition Successfully") :
                ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/update/price/{ranks}")
    public ResponseEntity<String> updateBookConditionPrice(@PathVariable("ranks") Integer ranks, @RequestBody BookCondition bookCondition) {
        if (ranks < 0) {
            return ResponseEntity.badRequest().body("You entered a wrong number");
        }

        BookCondition updatedBookCondition = bookConditionService.updateBookconditionPrice(ranks, bookCondition);
        return updatedBookCondition != null ?
                ResponseEntity.ok("We updated price in BookCondition Successfully") :
                ResponseEntity.notFound().build();
    }
}

