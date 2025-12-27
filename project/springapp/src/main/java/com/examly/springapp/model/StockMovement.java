package com.examly.springapp.model;

import jakarta.persistence.*;
@Entity

public class StockMovement {
    @Id
    

    private long movementId;
    private int quantity;
    private String movementType;
   
    public StockMovement(){}//default constructor

    public long getMovementId(){
        return movementId;
    }
    public void setMovementId(long movementId){
        this.movementId=movementId;
    }

    public int getQuantity(){
        return quantity;
    }
    public void setQuantity(int quantity){
        this.quantity=quantity;
    }

    public String getMovementType(){
        return movementType;
    }
    public void setMovementId(String movementType){
        this.movementType=movementType;
    }

    
}
