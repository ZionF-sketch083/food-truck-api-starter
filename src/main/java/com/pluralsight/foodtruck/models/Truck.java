package com.pluralsight.foodtruck.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

// One food truck, and one row of the trucks table.
@Entity
@Table(name = "trucks")
public class Truck {
    // The primary key; MySQL gives the number (auto-increment)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "truck_id")
    private int truckId;

    @Column(name = "name")
    private String name;

    @Column(name = "city")
    private String city;

    @Column(name = "food_type")
    private String foodType;

    @Column(name = "description")
    private String description;

    // JPA needs the empty constructor to build a Truck from a row
    public Truck() {
    }

    public Truck(int truckId, String name, String city, String foodType, String description) {
        this.truckId = truckId;
        this.name = name;
        this.city = city;
        this.foodType = foodType;
        this.description = description;
    }

    public int getTruckId() {
        return truckId;
    }

    public void setTruckId(int truckId) {
        this.truckId = truckId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getFoodType() {
        return foodType;
    }

    public void setFoodType(String foodType) {
        this.foodType = foodType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
