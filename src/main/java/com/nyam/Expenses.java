package com.nyam;

import jakarta.persistence.*;

@Entity
@Table(name  = "Expenses")
public class Expenses {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    private double amount;
    private String category;

    public Expenses(){}

    Expenses(double amount , String category){
        if(amount > 0){
            this.amount = amount;
        }else {
            System.out.println("enter a valid number ");
        }
        this.category = category;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return "Expenses{" +
                "id=" + id +
                ", amount=" + amount +
                ", category='" + category + '\'' +
                '}';
    }

}
