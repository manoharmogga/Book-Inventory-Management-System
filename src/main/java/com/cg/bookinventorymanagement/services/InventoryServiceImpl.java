package com.cg.bookinventorymanagement.services;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.bookinventorymanagement.Entities.Inventory;
import com.cg.bookinventorymanagement.repository.InventoryRepository;

import java.util.List;
import java.util.Optional;

@Service
public class InventoryServiceImpl implements InventoryService {

    @Autowired
    private InventoryRepository inventoryRepository;

    @Override
    public Inventory addInventory(Inventory inventory) {
        try {
	    	Inventory save= inventoryRepository.save(inventory);
        	if(save!=null) {
        		return save;  	       
        	}
        	return null;
        } catch (Exception e) {
            // Handle exception according to your requirements
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public Optional<Inventory> getInventoryById(int id) {
        try {
            return inventoryRepository.findById(id);
        } catch (Exception e) {
            // Handle exception according to your requirements
            e.printStackTrace();
            return Optional.empty();
        }
    }

    @Override
    public Inventory updateInventory(int id, Inventory inventory) {
        try {
            Optional<Inventory> findById = inventoryRepository.findById(id);
            if (findById.isPresent()) {
                Inventory invent2 = findById.get();
                invent2.setPurchased(inventory.getPurchased());
                return inventoryRepository.save(invent2);
            }
            return null;
        } catch (Exception e) {
            // Handle exception according to your requirements
            e.printStackTrace();
            return null;
        }
    }

	@Override
	public List<Inventory> getAllInventories() {
		List<Inventory> findAll = inventoryRepository.findAll();
		if(findAll!=null) {
		return findAll;
	}
		return null;
	}
}
