package com.examly.springapp.model;
import jakarta.persistence.*;
@Entity
public class StockEntry {
    @Id
    private long stockEntryId;
    private int quantity;
    
    public long getStockEntryId(){
        return stockEntryId;
    }
    public void setStockEntryId(long stockEntryId){
        this.stockEntryId=stockEntryId;
    }

    public int getQuantity(){
        return quantity;
    }
    public void setQuantity(int quantity){
        this.quantity=quantity;
    }

   
}
