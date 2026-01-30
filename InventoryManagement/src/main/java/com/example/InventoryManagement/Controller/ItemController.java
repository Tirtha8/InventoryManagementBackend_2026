package com.example.InventoryManagement.Controller;

import java.util.ArrayList;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.InventoryManagement.Model.Item;
import com.example.InventoryManagement.Model.ItemStatus;
import com.example.InventoryManagement.Service.ItemService;

@RestController
@RequestMapping("/app/")
public class ItemController {

    @Autowired
    private ItemService itemService;

    @RequestMapping("/")
    public String greet(){
        return "Welcome to INVENTORY MANAGEMENT! ";
    }

    @GetMapping("items/{itemId}")
    public ResponseEntity<Optional<Item>> getItem(@PathVariable long itemId){
        Optional<Item> item = itemService.getItem(itemId);
        if(item.isPresent())
            return ResponseEntity.ok(item);
        else
            return ResponseEntity.notFound().build();
    } 

    @GetMapping("item")
    public ResponseEntity<Optional<ArrayList<Item>>> getItemByStatusAndEnteredByUser(@RequestParam ItemStatus itemStatus, @RequestParam String itemEnteredByUser){
        Optional<ArrayList<Item>> item = itemService.getItemByStatusAndEnteredByUser(itemStatus, itemEnteredByUser);
        if(item.isPresent())
            return ResponseEntity.ok(item);
        else
            return ResponseEntity.notFound().build();
    } 

    @PostMapping("item")
    public ResponseEntity<Item> createItem(@RequestBody Item item) {
        Optional<Item> result = itemService.createItem(item);
        if(result.isPresent())
            return ResponseEntity.status(HttpStatus.CREATED).body(item);
        else
            return ResponseEntity.badRequest().build();
    }

    @PutMapping("item/{itemId}")
    public ResponseEntity<Item> updateItem(@PathVariable Long itemId, @RequestBody Item item) {
        Optional<Item> result = itemService.updateItem(itemId, item);
        if(result.isPresent())
            return ResponseEntity.status(HttpStatus.CREATED).body(item);
        else
            return ResponseEntity.notFound().build() ;
    }

    @DeleteMapping("item/{itemId}")
    public ResponseEntity<Item> deleteItem(@PathVariable Long itemId) {
        Optional<Item> result = itemService.deleteItem(itemId);
        if(result.isPresent())
            return ResponseEntity.status(HttpStatus.OK).build();
        else
            return ResponseEntity.notFound().build() ;
    }



    
}
