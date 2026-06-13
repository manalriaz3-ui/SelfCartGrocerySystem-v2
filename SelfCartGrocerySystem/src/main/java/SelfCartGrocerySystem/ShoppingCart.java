/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author Tabish.Ahmed
 */
package SelfCartGrocerySystem;

import java.util.ArrayList;

public class ShoppingCart {

    private ArrayList<GroceryProduct> items = new ArrayList<>();

    public void addItem(GroceryProduct item) {
        items.add(item);
    }

    public ArrayList<GroceryProduct> getItems() {
        return items;
    }

    public double getGrandTotal() {

        double total = 0;

        for (GroceryProduct item : items) {
            total += item.calculateTotal();
        }

        return total;
    }

    public void clearCart() {
        items.clear();
    }
}
