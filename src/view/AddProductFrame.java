package view;

import javax.swing.*;

import controller.controller;
import model.Gsc;

import java.awt.*;
import java.awt.event.*;
import java.sql.SQLException;

public class AddProductFrame extends JFrame {

    private JTextField nameField, qtyField, rateField, totalField;
    private JButton addButton, clearButton;

    public AddProductFrame() {
        setTitle("Add Product");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel nameLabel = new JLabel("Product Name:");
        nameField = new JTextField();

        JLabel qtyLabel = new JLabel("Product Quantity:");
        qtyField = new JTextField();

        JLabel rateLabel = new JLabel("Per Product Rate:");
        rateField = new JTextField();

        JLabel totalLabel = new JLabel("Total Price:");
        totalField = new JTextField();
        totalField.setEditable(false); // total is auto-calculated

        addButton = new JButton("Add Product");
        clearButton = new JButton("Clear");

        // Auto-calculate total price
        KeyAdapter calculateTotal = new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                try {
                    int qty = Integer.parseInt(qtyField.getText());
                    double rate = Double.parseDouble(rateField.getText());
                    totalField.setText(String.valueOf(qty * rate));
                } catch (Exception ex) {
                    totalField.setText("");
                }
            }
        };
        qtyField.addKeyListener(calculateTotal);
        rateField.addKeyListener(calculateTotal);

        // Add button
        addButton.addActionListener(e -> {
            String name = nameField.getText();
            int qty = Integer.parseInt(qtyField.getText());
            int rate = Integer.parseInt(rateField.getText());
            String total = totalField.getText();

            //if (name.isEmpty() || qty!=0 || rate!=0 || total.isEmpty()) {
               // JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
               
                controller db=new controller();
                Gsc s=new Gsc(name,qty,rate);
                try {
                	
					db.add(s);
					
				} catch (ClassNotFoundException | SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
                
                
                
               // return;
            //}
            	
            JOptionPane.showMessageDialog(this, "Product Added Successfully!");
            // You can add your database code here
        });

        // Clear button
        clearButton.addActionListener(e -> {
            nameField.setText("");
            qtyField.setText("");
            rateField.setText("");
            totalField.setText("");
        });

        // Add components to layout
        gbc.gridx = 0; gbc.gridy = 0; add(nameLabel, gbc);
        gbc.gridx = 1; add(nameField, gbc);

        gbc.gridx = 0; gbc.gridy = 1; add(qtyLabel, gbc);
        gbc.gridx = 1; add(qtyField, gbc);

        gbc.gridx = 0; gbc.gridy = 2; add(rateLabel, gbc);
        gbc.gridx = 1; add(rateField, gbc);

        gbc.gridx = 0; gbc.gridy = 3; add(totalLabel, gbc);
        gbc.gridx = 1; add(totalField, gbc);

        gbc.gridx = 0; gbc.gridy = 4; add(addButton, gbc);
        gbc.gridx = 1; add(clearButton, gbc);

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AddProductFrame::new);
    }
}
