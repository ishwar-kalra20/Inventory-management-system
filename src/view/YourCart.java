package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Vector;
import view.YourCart;


public class YourCart extends JFrame {

    JTextField txtOrderBy, txtOrderDate, txtTotalAmt, txtCash, txtReturn;
    JTable table;
    DefaultTableModel model;
    Connection con;
    PreparedStatement pst;
    ResultSet rs;

    public YourCart() {
        setTitle("Your Cart");
        setSize(750, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblOrderBy = new JLabel("Order by");
        lblOrderBy.setBounds(30, 20, 100, 25);
        add(lblOrderBy);

        txtOrderBy = new JTextField();
        txtOrderBy.setBounds(100, 20, 150, 25);
        add(txtOrderBy);

        JLabel lblDate = new JLabel("Order Date");
        lblDate.setBounds(300, 20, 100, 25);
        add(lblDate);

        txtOrderDate = new JTextField(new SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()));
        txtOrderDate.setBounds(380, 20, 120, 25);
        add(txtOrderDate);

        JLabel lblCart = new JLabel("CART PRODUCT :");
        lblCart.setFont(new Font("Arial", Font.BOLD, 14));
        lblCart.setBounds(30, 60, 200, 25);
        add(lblCart);

        JButton btnAddProduct = new JButton("ADD PRODUCT");
        btnAddProduct.setBounds(450, 60, 150, 25);
        add(btnAddProduct);

        // Table for Cart
        model = new DefaultTableModel(new String[]{"ID", "Product NAME", "Quantity", "Rate", "SubTotal"}, 0);
        table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(30, 100, 650, 250);
        add(scroll);

        // Bottom buttons
        JButton btnQR = new JButton("QR Code");
        btnQR.setBounds(30, 370, 100, 30);
        add(btnQR);

        JButton btnUpdate = new JButton("Update");
        btnUpdate.setBounds(250, 370, 100, 30);
        add(btnUpdate);

        JButton btnDelete = new JButton("Delete");
        btnDelete.setBounds(370, 370, 100, 30);
        add(btnDelete);

        JLabel lblTotal = new JLabel("Total Amt:");
        lblTotal.setBounds(30, 420, 80, 25);
        add(lblTotal);

        txtTotalAmt = new JTextField();
        txtTotalAmt.setBounds(120, 420, 100, 25);
        add(txtTotalAmt);

        JLabel lblCash = new JLabel("Cash:");
        lblCash.setBounds(250, 420, 50, 25);
        add(lblCash);

        txtCash = new JTextField();
        txtCash.setBounds(300, 420, 100, 25);
        add(txtCash);

        JLabel lblReturn = new JLabel("Return Cash:");
        lblReturn.setBounds(420, 420, 100, 25);
        add(lblReturn);

        txtReturn = new JTextField();
        txtReturn.setBounds(520, 420, 100, 25);
        add(txtReturn);

        JButton btnPurchase = new JButton("Purchase Order");
        btnPurchase.setBounds(120, 470, 150, 30);
        add(btnPurchase);

        JButton btnBack = new JButton("Go Back");
        btnBack.setBounds(350, 470, 150, 30);
        add(btnBack);

        // Connect to DB
        connect();

        // Load existing cart items
        loadCart();

        // Button Actions
        btnAddProduct.addActionListener(e -> addProduct());
        btnDelete.addActionListener(e -> deleteProduct());
        btnUpdate.addActionListener(e -> updateProduct());
        btnPurchase.addActionListener(e -> purchaseOrder());
        btnBack.addActionListener(e -> goBackToHome());
        btnQR.addActionListener(e -> showQRCode());
    }

    private void openYourCart() {
        YourCart cartWindow = new YourCart();
        cartWindow.setVisible(true);
        dispose(); // optional: close HomeView when opening cart
    }

    private void connect() {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/inventory", "root", "Ishwar@12");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "DB Error: " + e.getMessage());
        }
    }

    private void loadCart() {
        try {
            model.setRowCount(0);
            pst = con.prepareStatement("SELECT * FROM cart");
            rs = pst.executeQuery();
            while (rs.next()) {
                Vector<Object> v = new Vector<>();
                v.add(rs.getInt("id"));
                v.add(rs.getString("pname"));
                v.add(rs.getInt("qty"));
                v.add(rs.getDouble("rate"));
                v.add(rs.getDouble("subtotal"));
                model.addRow(v);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading cart: " + e.getMessage());
        }
        calcTotal();
    }

    private void calcTotal() {
        double sum = 0;
        for (int i = 0; i < model.getRowCount(); i++) {
            sum += Double.parseDouble(model.getValueAt(i, 4).toString());
        }
        txtTotalAmt.setText(String.valueOf(sum));
    }

    private void addProduct() {
        JOptionPane.showMessageDialog(this, "Redirecting to Add Product window...");
        // Example: new AddProduct().setVisible(true);
    }

    private void deleteProduct() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a product to delete!");
            return;
        }

        int id = Integer.parseInt(model.getValueAt(row, 0).toString());
        int confirm = JOptionPane.showConfirmDialog(this, "Really want to DELETE?", "Delete Order", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                pst = con.prepareStatement("DELETE FROM cart WHERE id=?");
                pst.setInt(1, id);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Product Deleted Successfully!");
                loadCart();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Delete Error: " + e.getMessage());
            }
        }
    }

    //   FIXED UPDATE — open UpdateProduct window with selected data
    private void updateProduct() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a product to update!");
            return;
        }

        String name = model.getValueAt(row, 1).toString();
        int qty = Integer.parseInt(model.getValueAt(row, 2).toString());
        double rate = Double.parseDouble(model.getValueAt(row, 3).toString());
        double subtotal = Double.parseDouble(model.getValueAt(row, 4).toString());

        UpdateProduct updateWindow = new UpdateProduct();
        updateWindow.setVisible(true);
        updateWindow.setProductData(name, qty, rate, subtotal);

        updateWindow.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                loadCart(); // refresh after updating
            }
        });
    }

    private void purchaseOrder() {
        JOptionPane.showMessageDialog(this, "Order placed successfully!");
        // Add your DB logic for purchase_history here
    }

    private void showQRCode() {
        ImageIcon qrIcon = new ImageIcon("C:\\path\\to\\qrcode.png"); // Change path
        JOptionPane.showMessageDialog(this, "", "Online Payment", JOptionPane.INFORMATION_MESSAGE, qrIcon);
    }

    private void goBackToHome() {
        dispose();
        new homeview().setVisible(true); //  Opens your home screen
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new YourCart().setVisible(true));
    }
}
