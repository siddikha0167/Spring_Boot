
package com.example.D9.Model;

public class Food {

    private int foodID;
    private String foodName;
    private String category;
    private double price;

    public Food() {
    }

    public Food(int id, String name, String category, double price) {
        this.foodID = id;
        this.foodName = name;
        this.category = category;
        this.price = price;
    }

    public int getFoodID() {
        return foodID;
    }

    public void setFoodID(int foodID) {
        this.foodID = foodID;
    }

    public String getFoodName() {
        return foodName;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Food ID: " + foodID +
               ", Food Name: " + foodName +
               ", Category: " + category +
               ", Price: " + price;
    }
}
