package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import controller.controller;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class homeview extends JFrame implements ActionListener {

    JButton addBtn, searchBtn, updateBtn, deleteBtn, purchaseBtn, historyBtn, showBtn, addToCartBtn, btnAddToCart, paymentBtn, btnYourCart;
    JTable table;
    DefaultTableModel model;

    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    public homeview() {
        setTitle("Inventory Management System");
        setSize(900, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        // ===== Buttons =====
        addBtn = new JButton("Add");
        searchBtn = new JButton("Search");
        updateBtn = new JButton("Update");
        deleteBtn = new JButton("Delete");
        purchaseBtn = new JButton("Purchase");
        historyBtn = new JButton("History");
        showBtn = new JButton("Show");
        addToCartBtn = new JButton("Add To Cart");
        btnAddToCart = new JButton("Max item");
        paymentBtn = new JButton("QR Window");
        btnYourCart = new JButton("Your Cart");

        JButton[] buttons = { addBtn, searchBtn, updateBtn, deleteBtn, purchaseBtn, historyBtn, showBtn,
                addToCartBtn, btnAddToCart, paymentBtn, btnYourCart };
        int x = 50;
        for (JButton b : buttons) {
            b.setBounds(x, 30, 100, 30);
            add(b);
            b.addActionListener(this);
            x += 105;
        }

        // ===== Table =====
        JLabel label = new JLabel("Low Inventory and Out of Stock Items");
        label.setFont(new Font("Tahoma", Font.BOLD, 16));
        label.setBounds(250, 80, 400, 30);
        add(label);

        model = new DefaultTableModel(new String[] { "Product Name", "Quantity", "Rate" }, 0);
        table = new JTable(model);
        JScrollPane pane = new JScrollPane(table);
        pane.setBounds(50, 130, 780, 280);
        add(pane);

        connect();
        showLowInventory();
        setVisible(true);
    }

    // ===== Connect to DB =====
    void connect() {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            con = controller.getConnection();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "DB Connection Error: " + e.getMessage());
        }
    }

    // ===== Show Low Inventory =====
    void showLowInventory() {
        try {
            model.setRowCount(0);
            ps = con.prepareStatement("SELECT * FROM product WHERE qty <= 5");
            rs = ps.executeQuery();
            while (rs.next()) {
                Object[] row = {
                        rs.getString("name"),
                        rs.getInt("qty"),
                        rs.getDouble("rate")
                };
                model.addRow(row);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    // ===== Button Actions =====
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == showBtn) {
            showLowInventory();
        } else if (e.getSource() == addBtn) {
            new AddProductFrame();
        } else if (e.getSource() == purchaseBtn) {
            new Cart("Example Product", 10, 50.0);
        } else if (e.getSource() == addToCartBtn) {
            new AddToCart();
        } else if (e.getSource() == searchBtn) {
            new Search();
        } else if (e.getSource() == updateBtn) {
            new UpdateProduct();
        } else if (e.getSource() == deleteBtn) {
            new Delete();
        } else if (e.getSource() == btnAddToCart) {
            new Maxitem();
        } else if (e.getSource() == historyBtn) {
            new PurchaseHistory();
        } else if (e.getSource() == paymentBtn) {
            new QRCodeWindow();
        } else if (e.getSource() == btnYourCart) {
            new YourCart();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(homeview::new);
    }
}
