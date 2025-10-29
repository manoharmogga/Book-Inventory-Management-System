package com.cg.bookinventorymanagement.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.cg.bookinventorymanagement.Entities.Book;
import com.cg.bookinventorymanagement.Entities.BookCondition;
import com.cg.bookinventorymanagement.Entities.Inventory;
import com.cg.bookinventorymanagement.repository.InventoryRepository;



public class InventoryServiceImplTest {

    @Mock
    private InventoryRepository inventoryRepository;

    @InjectMocks
    private InventoryServiceImpl inventoryService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testAddInventory() {
        // Arrange
        Book book = new Book();
        BookCondition bookCondition = new BookCondition();
        Inventory inventory = new Inventory(1, book, bookCondition, true);
        when(inventoryRepository.save(inventory)).thenReturn(inventory);
        // Act
        Inventory result = inventoryService.addInventory(inventory);
        // Assert
        assertNotNull(result);
        assertEquals(inventory.getInventoryID(), result.getInventoryID());
        assertEquals(inventory.getBook(), result.getBook());
        assertEquals(inventory.getBookCondition(), result.getBookCondition());
        assertEquals(inventory.getPurchased(), result.getPurchased());
        verify(inventoryRepository, times(1)).save(inventory);
    }

    @Test
    public void testGetInventoryById() {
        // Arrange
        int inventoryId = 1;
        Book book = new Book();
        BookCondition bookCondition = new BookCondition();
        Inventory inventory = new Inventory(inventoryId, book, bookCondition, true);
        when(inventoryRepository.findById(inventoryId)).thenReturn(Optional.of(inventory));
        // Act
        Optional<Inventory> result = inventoryService.getInventoryById(inventoryId);
        // Assert
        assertTrue(result.isPresent());
        assertEquals(inventory.getInventoryID(), result.get().getInventoryID());
        assertEquals(inventory.getBook(), result.get().getBook());
        assertEquals(inventory.getBookCondition(), result.get().getBookCondition());
        assertEquals(inventory.getPurchased(), result.get().getPurchased());
        verify(inventoryRepository, times(1)).findById(inventoryId);
    }

    @Test
    public void testGetInventoryById_NotFound() {
        // Arrange
        int inventoryId = 1;
        when(inventoryRepository.findById(inventoryId)).thenReturn(Optional.empty());
        // Act
        Optional<Inventory> result = inventoryService.getInventoryById(inventoryId);
        // Assert
        assertFalse(result.isPresent());
        verify(inventoryRepository, times(1)).findById(inventoryId);
    }

    @Test
    public void testUpdateInventory() {
        // Arrange
        int inventoryId = 1;
        Book book = new Book();
        BookCondition bookCondition = new BookCondition();
        Inventory existingInventory = new Inventory(inventoryId, book, bookCondition, true);
        Inventory updatedInventory = new Inventory(inventoryId, book, bookCondition, false);
        when(inventoryRepository.findById(inventoryId)).thenReturn(Optional.of(existingInventory));
        when(inventoryRepository.save(existingInventory)).thenReturn(updatedInventory);
        // Act
        Inventory result = inventoryService.updateInventory(inventoryId, updatedInventory);
        // Assert
        assertNotNull(result);
        assertEquals(updatedInventory.getInventoryID(), result.getInventoryID());
        assertEquals(updatedInventory.getBook(), result.getBook());
        assertEquals(updatedInventory.getBookCondition(), result.getBookCondition());
        assertEquals(updatedInventory.getPurchased(), result.getPurchased());
        verify(inventoryRepository, times(1)).findById(inventoryId);
        verify(inventoryRepository, times(1)).save(existingInventory);
    }

    @Test
    public void testUpdateInventory_NotFound() {
        // Arrange
        int inventoryId = 1;
        Book book = new Book();
        BookCondition bookCondition = new BookCondition();
        Inventory inventory = new Inventory(inventoryId, book, bookCondition, false);
        when(inventoryRepository.findById(inventoryId)).thenReturn(Optional.empty());
        // Act
        Inventory result = inventoryService.updateInventory(inventoryId, inventory);
        // Assert
        assertNull(result);
        verify(inventoryRepository, times(1)).findById(inventoryId);
    }
}
