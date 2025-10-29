package com.cg.bookinventorymanagement.controllers;


import org.springframework.web.bind.annotation.*;

import com.cg.bookinventorymanagement.Entities.BookCondition;
import com.cg.bookinventorymanagement.Entities.BookReview;
import com.cg.bookinventorymanagement.Entities.Inventory;
import com.cg.bookinventorymanagement.Exceptions.NotFoundException;
import com.cg.bookinventorymanagement.services.BookConditionService;
import com.cg.bookinventorymanagement.services.BookReviewService;
import com.cg.bookinventorymanagement.services.InventoryService;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;


@Controller
@RequestMapping("/api")
public class WebPageController {
	@Autowired
	public BookConditionService bookConditionService;
	
	@Autowired
	public InventoryService inventoryService;
	
	@Autowired
	public BookReviewService bookReviewService;

    private static final String DEFAULT_USERNAME = "admin";
    private static final String DEFAULT_PASSWORD = "password";

    @RequestMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String validateLogin(@RequestParam("username") String username,
                                @RequestParam("password") String password, Model model) {

        if (isValidUser(username, password)) {
            // Authentication successful
            model.addAttribute("message", "Login successful!");
            return "redirect:/api/mainpage"; // Redirect to the main page
        } else {
            // Authentication failed
            model.addAttribute("error", "Invalid username or password. Please try again.");
            return "login"; // Return to the login page with an error message
        }
    }

    // Check if the provided username and password are valid
    private boolean isValidUser(String username, String password) {
        return DEFAULT_USERNAME.equals(username) && DEFAULT_PASSWORD.equals(password);
    }

    @RequestMapping("/mainpage")
    public String getMainPage() {
        return "mainpage";
    }
    @RequestMapping("/error")
    public String handleError() {
        return "error_page";
    }

    public String getErrorPath() {
        return "/error";
    }

    @GetMapping("/bookconditions/all")
    public String getBookConditionDetails(Model model) {
        List<BookCondition> bookConditions = bookConditionService.getAllBookConditions();
        model.addAttribute("bookConditions", bookConditions);
        return "bookcondition_details";
    }

    @GetMapping("/bookconditions/update/{ranks}")
    public String showUpdateBookCondition(@PathVariable("ranks") Integer ranks, Model model) {
        BookCondition bookCondition = bookConditionService.getBookConditionById(ranks);
        model.addAttribute("bookCondition", bookCondition);
        return "update_bookcondition_form";
    }

    @PostMapping("/bookconditions/update")
    public String updateBookCondition(@ModelAttribute BookCondition bookCondition, Model model) {
        // Update book condition details
        BookCondition updatedBookCondition = bookConditionService.addBookCondition(bookCondition);
        model.addAttribute("updatedBookCondition", updatedBookCondition);
        return "success";
    }

    

    @GetMapping("/bookconditiondetails")
    public String getBookCondition(Model model) {
    	List<BookCondition> bookConditions = BookConditionService.getAllBookCondition();
         model.addAttribute("bookConditions", bookConditions);
        return "bookcondition"; // Return the Thymeleaf template name for book condition page
    }
    @GetMapping("/bookconditionsupdate")
    public String showBookConditionsUpdate(Model model) {
        return "bookconditionsupdate"; // This should match the Thymeleaf template name for bookconditionsupdate.html
    }

    @GetMapping("/bookreviewdetails")
    public String getBookReview(Model model) {
    	List<BookReview> bookReviews = BookReviewService.getAllBookReviews();
        model.addAttribute("bookReviews", bookReviews);
        return "bookreview"; // Return the Thymeleaf template name for book review page
    }
    
    @GetMapping("/bookinventorydetails/all")
    public String getBookInventoryDetails(Model model) {
        List<Inventory> inventories = inventoryService.getAllInventories();
        model.addAttribute("inventories", inventories);
        return "bookinventory_details";
    }

    @GetMapping("/bookinventory/updated/{inventoryID}")
    public String showUpdateBookInventory(@PathVariable("inventoryID") int inventoryID, Model model) {
        Optional<Inventory> inventory = inventoryService.getInventoryById(inventoryID);
        model.addAttribute("inventory", inventory.orElse(new Inventory()));
        return "update_bookinventory";
    }

    @PostMapping("/bookinventory/updated")
    public String updateBookInventory(@ModelAttribute("inventory") Inventory inventory, Model model) {
        // Update book inventory details
        Inventory updatedInventory = inventoryService.updateInventory(inventory.getInventoryID(), inventory);
        model.addAttribute("updatedInventory", updatedInventory);
        return "inventorysuccess";
    }

    @GetMapping("/bookinventorydetails")
    public String getBookInventory(Model model) {
    	List<Inventory> bookInventories = InventoryService.getAllBookInventories();
        model.addAttribute("bookInventories", bookInventories);
        return "bookinventory"; // Return the Thymeleaf template name for book inventory page
    }
    @GetMapping("/postBookCondition")
    public String showPostBookConditionForm(Model model) {
        model.addAttribute("bookCondition", new BookCondition());
        return "postBookCondition";
    }

    @PostMapping("/bookconditions/post")
    public String postBookCondition(@ModelAttribute BookCondition bookCondition, Model model) {
        if (bookCondition == null) {
            model.addAttribute("error", "You entered null value or empty value");
            return "error_page";
        }
        model.addAttribute("bookCondition", bookCondition);
        return "book_condition_posted"; 
    }
    
    @GetMapping("/bookreviews/all")
    public String getAllBookReviews(Model model) {
        List<BookReview> reviews = BookReviewService.getAllBookReviews();
        model.addAttribute("reviews", reviews);
        return "bookreviews";
    }

    @GetMapping("/updated/{isbn}")
    public String showUpdateBookReview(@PathVariable String isbn, Model model) {
        BookReview review = bookReviewService.getBookReview(isbn);
        model.addAttribute("review", review);
        return "update_bookreview";
    }

    @PostMapping("/bookreviews/updated/{isbn}")
    public String updateBookReviewComments(
            @PathVariable String isbn,
            @RequestParam Integer rating,
            @RequestParam String comments,
            Model model
    ) {
        BookReview review = bookReviewService.getBookReview(isbn);
        if (review != null) {
            review.setRating(rating);
            review.setComments(comments);
            bookReviewService.updateBookReviewComments(isbn, review);
            model.addAttribute("updatedReview", review);
            return "reviewsuccess";
        } else {
            throw new NotFoundException("Book Review not found");
        }
    }

    @PostMapping("/bookreviews/post")
    public String postBookReview(@ModelAttribute BookReview bookReview, Model model) {
        if (bookReview == null) {
            model.addAttribute("error", "You entered null value or empty value");
            return "error_page";
        }

        BookReview addedBookReview = bookReviewService.addBookReview(bookReview);
        if (addedBookReview != null) {
            model.addAttribute("addedBookReview", addedBookReview);
            return "book_review_posted";
        } else {
            model.addAttribute("error", "Failed to add the Book Review");
            return "error_page";
        }
    }
    
    @GetMapping("/inventory/post")
    public String showBookInventoryInputForm(Model model) {
        model.addAttribute("inventory", new Inventory());
        return "postBookInventory";
    }

    @PostMapping("/inventory/display")
    public String processBookInventoryInput(@ModelAttribute Inventory inventory, Model model) {
    	if (inventory == null) {
            model.addAttribute("error", "You entered null value or empty value");
            return "error_page";
        }
        model.addAttribute("inventory", inventory);
        return "book_inventory_posted";
    }

}
