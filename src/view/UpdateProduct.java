package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import controller.controller; // use your existing controller class

public class UpdateProduct extends JFrame {

    private JTextField txtName, txtQuantity, txtRate, txtTotal;
    private JButton btnUpdate, btnClear;

    public UpdateProduct() {
        setTitle("Update Product");
        setSize(350, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(6, 2, 10, 10));

        JLabel lblName = new JLabel("Product Name");
        JLabel lblQuantity = new JLabel("Product Quantity");
        JLabel lblRate = new JLabel("Per Product Rate");
        JLabel lblTotal = new JLabel("Total Price");

        txtName = new JTextField();
        txtQuantity = new JTextField();
        txtRate = new JTextField();
        txtTotal = new JTextField();

        btnUpdate = new JButton("Update Product");
        btnClear = new JButton("Clear");

        add(lblName);
        add(txtName);
        add(lblQuantity);
        add(txtQuantity);
        add(lblRate);
        add(txtRate);
        add(lblTotal);
        add(txtTotal);
        add(btnUpdate);
        add(btnClear);
        
        // Auto calculate total
        txtQuantity.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                calculateTotal();
            }
        });

        txtRate.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                calculateTotal();
            }
        });

        // Update button
        btnUpdate.addActionListener(e -> updateProduct());

        // Clear button
        btnClear.addActionListener(e -> clearFields());
    }

    //   New method: used by YourCart.java to send data into this form
    public void setProductData(String name, int qty, double rate, double total) {
        txtName.setText(name);
        txtQuantity.setText(String.valueOf(qty));
        txtRate.setText(String.valueOf(rate));
        txtTotal.setText(String.valueOf(total));
    }

    private void calculateTotal() {
        try {
            int qty = Integer.parseInt(txtQuantity.getText());
            double rate = Double.parseDouble(txtRate.getText());
            double total = qty * rate;
            txtTotal.setText(String.valueOf(total));
        } catch (Exception ex) {
            txtTotal.setText("");
        }
    }

    private void updateProduct() {
        String name = txtName.getText().trim();
        String qty = txtQuantity.getText().trim();
        String rate = txtRate.getText().trim();
        String total = txtTotal.getText().trim();

        if (name.isEmpty() || qty.isEmpty() || rate.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }

        try (Connection con = controller.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "UPDATE product SET qty=?, rate=?, total=? WHERE pname=?"
            );
            ps.setInt(1, Integer.parseInt(qty));
            ps.setDouble(2, Double.parseDouble(rate));
            ps.setDouble(3, Double.parseDouble(total));
            ps.setString(4, name);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Product updated successfully!");
                dispose(); // close after update
            } else {
                JOptionPane.showMessageDialog(this, "Product not found!");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void clearFields() {
        txtName.setText("");
        txtQuantity.setText("");
        txtRate.setText("");
        txtTotal.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new UpdateProduct().setVisible(true));
    }
}
