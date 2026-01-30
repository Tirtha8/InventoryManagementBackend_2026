package com.example.InventoryManagement.Model;
import java.time.LocalDateTime;
// import javax.persistenc

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;

@Entity
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "item_seq")
    @SequenceGenerator(name = "item_seq", sequenceName = "item_sequence", initialValue = 1000, allocationSize = 1)
    private Long itemId;
    
    private String itemName;
    private String itemEnteredByUser;
    private LocalDateTime itemEnteredDate;
    private Float itemBuyingPrice;
    private Float itemSellingPrice;
    private LocalDateTime itemLastModifiedDate;
    private String itemLastModifiedByUser;

    @Enumerated(EnumType.STRING)
    private ItemStatus itemStatus;    

    public Item() {
    }

    public Item(Long itemId, String itemName, String itemEnteredByUser, LocalDateTime itemEnteredDate, Float itemBuyingPrice,
            Float itemSellingPrice, LocalDateTime itemLastModifiedDate, String itemLastModifiedByUser, ItemStatus itemStatus) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.itemEnteredByUser = itemEnteredByUser;
        this.itemEnteredDate = itemEnteredDate;
        this.itemBuyingPrice = itemBuyingPrice;
        this.itemSellingPrice = itemSellingPrice;
        this.itemLastModifiedDate = itemLastModifiedDate;
        this.itemLastModifiedByUser = itemLastModifiedByUser;
        this.itemStatus = itemStatus;
    }

    public Long getItemId() {
        return itemId;
    }

    public void setItemId(Long itemId) {
        this.itemId = itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getItemEnteredByUser() {
        return itemEnteredByUser;
    }

    public void setItemEnteredByUser(String itemEnteredByUser) {
        this.itemEnteredByUser = itemEnteredByUser;
    }

    public LocalDateTime getItemEnteredDate() {
        return itemEnteredDate;
    }

    public void setItemEnteredDate(LocalDateTime itemEnteredDate) {
        this.itemEnteredDate = itemEnteredDate;
    }

    public Float getItemBuyingPrice() {
        return itemBuyingPrice;
    }

    public void setItemBuyingPrice(Float itemBuyingPrice) {
        this.itemBuyingPrice = itemBuyingPrice;
    }

    public Float getItemSellingPrice() {
        return itemSellingPrice;
    }

    public void setItemSellingPrice(Float itemSellingPrice) {
        this.itemSellingPrice = itemSellingPrice;
    }

    public LocalDateTime getItemLastModifiedDate() {
        return itemLastModifiedDate;
    }

    public void setItemLastModifiedDate(LocalDateTime itemLastModifiedDate) {
        this.itemLastModifiedDate = itemLastModifiedDate;
    }

    public String getItemLastModifiedByUser() {
        return itemLastModifiedByUser;
    }

    public void setItemLastModifiedByUser(String itemLastModifiedByUser) {
        this.itemLastModifiedByUser = itemLastModifiedByUser;
    }

    public ItemStatus getItemStatus() {
        return itemStatus;
    }

    public void setItemStatus(ItemStatus itemStatus) {
        this.itemStatus = itemStatus;
    }

    @Override
    public String toString() {
        return "Item [getItemId()=" + getItemId() + ", getItemName()=" + getItemName() + ", getItemEnteredByUser()="
                + getItemEnteredByUser() + ", getItemEnteredDate()=" + getItemEnteredDate() + ", getItemBuyingPrice()="
                + getItemBuyingPrice() + ", getItemSellingPrice()=" + getItemSellingPrice()
                + ", getItemLastModifiedDate()=" + getItemLastModifiedDate() + ", getItemLastModifiedByUser()="
                + getItemLastModifiedByUser() + ", getItemStatus()=" + getItemStatus() + "]";
    }

    

    
}
