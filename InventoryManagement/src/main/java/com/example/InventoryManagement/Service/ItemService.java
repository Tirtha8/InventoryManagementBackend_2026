package com.example.InventoryManagement.Service;

import java.sql.Date;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.InventoryManagement.Model.Item;
import com.example.InventoryManagement.Model.ItemStatus;
import com.example.InventoryManagement.Repository.ItemRepository;

@Service
public class ItemService {
    
    // List<Item> items = new ArrayList<>(Arrays.asList(
    //     new Item(101, "item_x1", "user1", LocalDateTime.now(), 25, 40, LocalDateTime.now(), "user2", ItemStatus.AVAILABLE),
    //     new Item(102, "item_x2", "user3", LocalDateTime.now(), 21, 30, LocalDateTime.now(), "user1", ItemStatus.SOLD),
    //     new Item(103, "item_y1", "user4", LocalDateTime.now(), 28, 60, LocalDateTime.now(), "user2", ItemStatus.AVAILABLE),
    //     new Item(104, "item_y2", "user2", LocalDateTime.now(), 27, 70, LocalDateTime.now(), "user5", ItemStatus.SOLD),
    //     new Item(105, "item_z1", "user5", LocalDateTime.now(), 35, 50, LocalDateTime.now(), "user3", ItemStatus.AVAILABLE)
    // ));

    @Autowired
    private ItemRepository itemRepository;

    public Optional<Item> getItem(long id){
        return itemRepository.findById(id);
        // return item.stream().filter(item -> item.getItemId() == id ).findFirst().orElse(new Item());
    }

    public Optional<ArrayList<Item>> getItemByStatusAndEnteredByUser(ItemStatus status, String enteredBy){
        ArrayList<Item> list = new ArrayList<>();
        list = itemRepository.findByItemStatusAndItemEnteredByUser(status, enteredBy);
        return Optional.of(list);
    }

    public Optional<Item> createItem(Item item) {
        if (item.getItemId() != null &&
            itemRepository.existsById(item.getItemId())) {
            return Optional.empty();
        }
        return Optional.of(itemRepository.save(item));
    }

    public Optional<Item> updateItem(Long itemId, Item item) {
        if (!itemRepository.existsById(itemId)) {
            return Optional.empty();
        }
        item.setItemId(itemId);
        return Optional.of(itemRepository.save(item));
    }

    public Optional<Item> deleteItem(Long itemId) {
        if (!itemRepository.existsById(itemId)) {
            return Optional.empty();
        }
        else{
            Optional<Item> item = itemRepository.findById(itemId);
            itemRepository.deleteById(itemId);
            return item;
        }
        // item.setItemId(itemId);
        // return Optional.of(itemRepository.save(item));


    }


}
