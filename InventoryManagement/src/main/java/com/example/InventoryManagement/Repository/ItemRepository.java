package com.example.InventoryManagement.Repository;

import java.util.ArrayList;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.InventoryManagement.Model.Item;
import com.example.InventoryManagement.Model.ItemStatus;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {
 
    // public ArrayList<Item> findByStatus(String status);
    public ArrayList<Item> findByItemStatusAndItemEnteredByUser(ItemStatus itemStatus, String itemEnteredByUser);

}
