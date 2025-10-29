package com.cg.bookinventorymanagement.services;


import java.util.List;
import java.util.Optional;

import com.cg.bookinventorymanagement.Entities.Inventory;

public interface InventoryService {
    Inventory addInventory(Inventory inventory);

    Optional<Inventory> getInventoryById(int id);

    Inventory updateInventory(int id, Inventory inventory);

	List<Inventory> getAllInventories();

	static List<Inventory> getAllBookInventories() {
		// TODO Auto-generated method stub
		return null;
	}
}
