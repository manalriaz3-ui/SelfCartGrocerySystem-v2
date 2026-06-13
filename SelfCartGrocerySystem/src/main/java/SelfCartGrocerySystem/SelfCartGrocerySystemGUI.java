/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author Tabish.Ahmed
 */
package SelfCartGrocerySystem;

import javax.swing.*;
import java.awt.*;

public class SelfCartGrocerySystemGUI extends JFrame {

    JComboBox<String> productBox;
    JTextField quantityField;
    JTextField customerField;

    JTextArea cartArea;
    JTextArea receiptArea;

    JButton addButton, checkoutButton, clearButton;

    ShoppingCart cart = new ShoppingCart();

    public SelfCartGrocerySystemGUI() {

        setTitle("SelfCartGrocerySystem");
        setSize(700, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());
        setLocationRelativeTo(null);

        JLabel title = new JLabel("SELF CART GROCERY SYSTEM");
        title.setFont(new Font("Arial", Font.BOLD, 18));

        String[] products = {
                "Milk","Bread","Rice","Eggs","Sugar","Tea",
                "Coffee","Chocolates","Noodles","Flour","Wheat",
                "Salt","Vinegar","Condensed Milk","Biscuits",
                "Juice","Chips","Wafers"
        };

        customerField = new JTextField(15);
        productBox = new JComboBox<>(products);
        quantityField = new JTextField(10);

        cartArea = new JTextArea(8, 45);
        cartArea.setEditable(false);

        receiptArea = new JTextArea(10, 45);
        receiptArea.setEditable(false);

        addButton = new JButton("Add To Cart");
        checkoutButton = new JButton("Checkout");
        clearButton = new JButton("Clear Cart");

        add(title);

        add(new JLabel("Customer Name:"));
        add(customerField);

        add(new JLabel("Product:"));
        add(productBox);

        add(new JLabel("Quantity:"));
        add(quantityField);

        add(addButton);
        add(checkoutButton);
        add(clearButton);

        add(new JLabel("CART ITEMS:"));
        add(new JScrollPane(cartArea));

        add(new JLabel("RECEIPT:"));
        add(new JScrollPane(receiptArea)); 
        
        addButton.addActionListener(e -> {

            try {

                String product = productBox.getSelectedItem().toString();
                int qty = Integer.parseInt(quantityField.getText());

                double price = getPrice(product);

                GroceryProduct item =
                        new GroceryProduct(product, price, qty);

                cart.addItem(item);

                JOptionPane.showMessageDialog(this,
                        "Added to cart!");

                quantityField.setText("");

                updateCartArea(); 

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(this,
                        "Enter valid quantity!");
            }
        });
        checkoutButton.addActionListener(e -> {

            receiptArea.setText("");

            receiptArea.append("===== SELF CART GROCERY SYSTEM =====\n\n");
            receiptArea.append("Customer: " + customerField.getText() + "\n\n");

            for (GroceryProduct item : cart.getItems()) {

                receiptArea.append(
                        item.getName() +
                        " | Qty: " + item.getQuantity() +
                        " | Price: " + item.getPrice() +
                        " | Total: Rs." + item.calculateTotal() +
                        "\n"
                );
            }

            receiptArea.append("\nGRAND TOTAL: Rs." + cart.getGrandTotal());
            receiptArea.append("\n\nThank you for shopping!");
        });
        clearButton.addActionListener(e -> {

            cart.clearCart();
            cartArea.setText("");
            receiptArea.setText("");
            quantityField.setText("");
        });

        setVisible(true);
    }
    private double getPrice(String product) {

        switch (product) {

            case "Milk": return 250;
            case "Bread": return 120;
            case "Rice": return 300;
            case "Eggs": return 350;
            case "Sugar": return 180;
            case "Tea": return 450;
            case "Coffee": return 600;
            case "Chocolates": return 200;
            case "Noodles": return 90;
            case "Flour": return 220;
            case "Wheat": return 280;
            case "Salt": return 60;
            case "Vinegar": return 150;
            case "Condensed Milk": return 320;
            case "Biscuits": return 100;
            case "Juice": return 180;
            case "Chips": return 80;
            case "Wafers": return 70;

            default: return 0;
        }
    }
    private void updateCartArea() {

        cartArea.setText("");

        for (GroceryProduct item : cart.getItems()) {

            cartArea.append(
                    item.getName() +
                    " | Qty: " + item.getQuantity() +
                    " | Total: Rs." + item.calculateTotal() +
                    "\n"
            );
        }
    }

    // MAIN
    public static void main(String[] args) {

        new SelfCartGrocerySystemGUI();
    }
}