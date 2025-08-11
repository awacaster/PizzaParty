package com.example.pizzaorder;

import java.util.List;

public class PizzaOrder {
    public String name, phone, email, address;
    public String size;
    public List<String> toppings;
    public double price;

    public PizzaOrder(String name, String phone, String email, String address, String size, List<String> toppings) {
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.size = size;
        this.toppings = toppings;
        this.price = calculatePrice();
    }

    public double calculatePrice() {
        double basePrice = switch (size) {
            case "Small" -> 8;
            case "Medium" -> 10;
            case "Large" -> 12;
            default -> 0;
        };
        return basePrice + toppings.size() * 1.5;
    }

    public String getSummary() {
        return "Name: " + name + "\nPhone: " + phone + "\nEmail: " + email +
                "\nAddress: " + address + "\nSize: " + size +
                "\nToppings: " + String.join(", ", toppings) +
                "\nTotal Price: $" + price;
    }
}
