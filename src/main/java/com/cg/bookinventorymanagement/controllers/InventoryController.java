package com.cg.bookinventorymanagement.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.cg.bookinventorymanagement.Entities.Inventory;
import com.cg.bookinventorymanagement.Exceptions.InvalidDataException;
import com.cg.bookinventorymanagement.Exceptions.NotFoundException;
import com.cg.bookinventorymanagement.services.InventoryService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/bookinventory")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;
    
    @GetMapping
    public ResponseEntity<List<Inventory>> getAllInventories() {
        List<Inventory> allInventories = inventoryService.getAllInventories();
        if (allInventories != null && !allInventories.isEmpty()) {
            return ResponseEntity.ok(allInventories);
        } else {
            throw new NotFoundException("Inventories list Not Found");
        }
    }

    @PostMapping("/post")
    public ResponseEntity<String> addInventory(@RequestBody Inventory inventory) {
        if (inventory == null) {
            return ResponseEntity.badRequest().body("You entered null value or empty value");
        }

        try {
            Inventory addedInventory = inventoryService.addInventory(inventory);
            return ResponseEntity.ok("Added New Inventory data Successfully");
        } catch (InvalidDataException e) {
//            e.printStackTrace();
            throw e;
        } catch (Exception e) {
//            e.printStackTrace();
            throw new InvalidDataException("Failed to add inventory");
        }
    }

    @GetMapping("/{bookInventoryId}")
    public ResponseEntity<Inventory> getInventoryById(@PathVariable("bookInventoryId") int bookInventoryId) {
        try {
            Optional<Inventory> inventoryById = inventoryService.getInventoryById(bookInventoryId);
            if (inventoryById.isPresent()) {
                return ResponseEntity.ok(inventoryById.get());
            } else {
                throw new NotFoundException("BookInventoryId not found");
            }
        } catch (NotFoundException e) {
//            e.printStackTrace();
            throw e;
        } catch (Exception e) {
//            e.printStackTrace();
            throw new NotFoundException("Failed to retrieve inventory");
        }
    }

    @PutMapping("/update/purchased/{inventoryId}")
    public ResponseEntity<String> updateInventory(@PathVariable("inventoryId") int inventoryId, @RequestBody Inventory inventory) {
        if (inventoryId < 0) {
            return ResponseEntity.badRequest().body("You entered a wrong number");
        }

        try {
            Inventory updatedInventory = inventoryService.updateInventory(inventoryId, inventory);
            return updatedInventory != null ?
                    ResponseEntity.ok("We updated Purchased Detail in Inventory Successfully") :
                    ResponseEntity.notFound().build();
        } catch (NotFoundException e) {
//            e.printStackTrace();
            throw e;
        } catch (Exception e) {
//            e.printStackTrace();
            throw new NotFoundException("Failed to update inventory");
        }
    }

}

