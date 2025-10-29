package com.cg.bookinventorymanagement.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.cg.bookinventorymanagement.Entities.BookCondition;
import com.cg.bookinventorymanagement.repository.BookConditionRepository;

public class BookConditionServiceImplTest {

    @Mock
    private BookConditionRepository bookConditionDAO;

    @InjectMocks
    private BookConditionServiceImpl bookConditionService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testAddBookCondition_ValidData_ReturnsSavedBookCondition() {
        BookCondition bookCondition = new BookCondition();
        when(bookConditionDAO.save(bookCondition)).thenReturn(bookCondition);

        BookCondition result = bookConditionService.addBookCondition(bookCondition);

        assertEquals(bookCondition, result);
        verify(bookConditionDAO, times(1)).save(bookCondition);
    }

    @Test
    public void testAddBookCondition_NullData_ReturnsNull() {
        BookCondition bookCondition = new BookCondition();
        when(bookConditionDAO.save(bookCondition)).thenReturn(null);

        BookCondition result = bookConditionService.addBookCondition(bookCondition);

        assertNull(result);
        verify(bookConditionDAO, times(1)).save(bookCondition);
    }

    @Test
    public void testGetBookConditionById_ExistingId_ReturnsBookCondition() {
        int ranks = 1;
        BookCondition bookCondition = new BookCondition();
        when(bookConditionDAO.findById(ranks)).thenReturn(Optional.of(bookCondition));

        BookCondition result = bookConditionService.getBookConditionById(ranks);

        assertEquals(bookCondition, result);
        verify(bookConditionDAO, times(1)).findById(ranks);
    }

    @Test
    public void testGetBookConditionById_NonExistingId_ReturnsNull() {
        int ranks = 17;
        when(bookConditionDAO.findById(ranks)).thenReturn(Optional.empty());

        BookCondition result = bookConditionService.getBookConditionById(ranks);

        assertNull(result);
        verify(bookConditionDAO, times(1)).findById(ranks);
    }

    @Test
    public void testUpdateBookCondition() {
        // Arrange
        int ranks = 1;
        BookCondition existingBookCondition = new BookCondition(ranks, "Good", "Detailed description", 20.0);
        BookCondition updatedBookCondition = new BookCondition(ranks, "Excellent", "Updated description", 25.0);

        when(bookConditionDAO.findById(ranks)).thenReturn(Optional.of(existingBookCondition));
        when(bookConditionDAO.save(existingBookCondition)).thenReturn(updatedBookCondition);

        // Act
        BookCondition result = bookConditionService.updateBookconditionFullDescription(ranks, updatedBookCondition);

        // Assert
        assertNotNull(result);
        assertEquals(updatedBookCondition, result);
        verify(bookConditionDAO, times(1)).findById(ranks);
        verify(bookConditionDAO, times(1)).save(existingBookCondition);
    }

    @Test
    public void testUpdateBookCondition_NotFound() {
        // Arrange
        int ranks = 1;
        BookCondition bookCondition = new BookCondition(ranks, "Good", "Detailed description", 20.0);

        when(bookConditionDAO.findById(ranks)).thenReturn(Optional.empty());

        // Act
        BookCondition result = bookConditionService.updateBookconditionFullDescription(ranks, bookCondition);

        // Assert
        assertNull(result);
        verify(bookConditionDAO, times(1)).findById(ranks);
    }

    // Add more test cases for other methods
}

