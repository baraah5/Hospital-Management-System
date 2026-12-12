package com.hospital.domain;

public class Medicine {
    private final int id;
    private String name;
    private float price;
    private int quantity;

    public Medicine(int id, String name, float price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public boolean reduce(int amount) {
        if (quantity < amount) return false;
        quantity -= amount;
        return true;
    }
    public int getId() { return id; }
    public String getName() { return name; }
    public float getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public void setPrice(float p) { this.price = p; }
    public void setQuantity(int q) { this.quantity = q; }

    @Override public String toString() {
        return "Medicine [" + id + ", " + name + ", $" + price + ", qty=" + quantity + "]";
    }
}