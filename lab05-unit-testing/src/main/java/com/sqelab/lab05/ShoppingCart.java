package com.sqelab.lab05;

import java.util.HashMap;
import java.util.Map;

public class ShoppingCart {
    private final Map<String, Item> items = new HashMap<>();
    private double discountPercent;

    public void addItem(String name, double price, int quantity) {
        if (name == null || name.isBlank() || !Double.isFinite(price)
                || price <= 0 || quantity <= 0) {
            throw new IllegalArgumentException("Enter a name, positive price, and positive quantity");
        }
        Item item = items.get(name);
        if (item == null) {
            items.put(name, new Item(price, quantity));
        } else {
            item.quantity += quantity;
        }
    }

    public double getTotal() {
        double subtotal = 0;
        for (Item item : items.values()) {
            subtotal += item.price * item.quantity;
        }
        return subtotal * (1 - discountPercent / 100.0);
    }

    public void applyDiscount(double percent) {
        if (!Double.isFinite(percent) || percent < 0 || percent > 50) {
            throw new IllegalArgumentException("Discount must be between 0 and 50 percent");
        }
        discountPercent = percent;
    }

    public boolean removeItem(String name) {
        return items.remove(name) != null;
    }

    public int getItemCount() {
        int count = 0;
        for (Item item : items.values()) {
            count += item.quantity;
        }
        return count;
    }

    private static class Item {
        private final double price;
        private int quantity;

        private Item(double price, int quantity) {
            this.price = price;
            this.quantity = quantity;
        }
    }
}
