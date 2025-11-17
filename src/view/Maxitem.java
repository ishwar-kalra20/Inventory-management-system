package view;

import javax.swing.*;
import java.awt.*;

public class Maxitem extends JFrame {
    private JTextField txtProductName, txtAvailableQty, txtPurchaseQty, txtRate, txtTotalPrice;
    private JButton btnAdd, btnCancel;

    // Example data — in real app, pass these values from DB or HomeView
    private int availableQty = 2;
    private double ratePerItem = 45.0;

    public Maxitem() {
        setTitle("Add To Cart");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        JLabel lblProductName = new JLabel("Product Name");
        lblProductName.setBounds(30, 30, 150, 25);
        add(lblProductName);

        txtProductName = new JTextField("asdf");
        txtProductName.setBounds(180, 30, 150, 25);
        txtProductName.setEditable(false);
        add(txtProductName);

        JLabel lblAvailable = new JLabel("Qty Available " + availableQty + ". How many want?");
        lblAvailable.setBounds(30, 70, 300, 25);
        add(lblAvailable);

        txtPurchaseQty = new JTextField();
        txtPurchaseQty.setBounds(180, 100, 150, 25);
        add(txtPurchaseQty);

        JLabel lblRate = new JLabel("Per Product Rate");
        lblRate.setBounds(30, 140, 150, 25);
        add(lblRate);

        txtRate = new JTextField(String.valueOf(ratePerItem));
        txtRate.setBounds(180, 140, 150, 25);
        txtRate.setEditable(false);
        add(txtRate);

        JLabel lblTotal = new JLabel("Total Price");
        lblTotal.setBounds(30, 180, 150, 25);
        add(lblTotal);

        txtTotalPrice = new JTextField();
        txtTotalPrice.setBounds(180, 180, 150, 25);
        txtTotalPrice.setEditable(false);
        add(txtTotalPrice);

        // ===== Buttons =====
        btnAdd = new JButton("Add To Cart");
        btnAdd.setBounds(80, 230, 120, 30);
        add(btnAdd);

        btnCancel = new JButton("Cancel");
        btnCancel.setBounds(220, 230, 100, 30);
        add(btnCancel);

        // ===== Action Listeners =====
        btnAdd.addActionListener(e -> addToCart());
        btnCancel.addActionListener(e -> dispose());

        // Optional: calculate total live when typing qty
        txtPurchaseQty.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                calculateTotal();
            }
        });

        setVisible(true);
    }

    private void addToCart() {
        try {
            int qty = Integer.parseInt(txtPurchaseQty.getText().trim());

            if (qty <= 0) {
                JOptionPane.showMessageDialog(this, "Please enter a valid quantity!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (qty > availableQty) {
                JOptionPane.showMessageDialog(this,
                        "Purchase quantity must be less than or equal to available quantity",
                        "Message Box",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            double total = qty * ratePerItem;
            txtTotalPrice.setText(String.valueOf(total));

            JOptionPane.showMessageDialog(this, "Item added to cart successfully!");

            // TODO: Add code here to insert cart info into MySQL (if needed)
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void calculateTotal() {
        try {
            int qty = Integer.parseInt(txtPurchaseQty.getText().trim());
            if (qty > 0 && qty <= availableQty) {
                double total = qty * ratePerItem;
                txtTotalPrice.setText(String.valueOf(total));
            } else {
                txtTotalPrice.setText("");
            }
        } catch (NumberFormatException e) {
            txtTotalPrice.setText("");
        }
    }

    // ===== MAIN =====
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Maxitem::new);
    }
}
