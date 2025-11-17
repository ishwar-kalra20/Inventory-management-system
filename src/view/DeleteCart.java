package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.Vector;

public class DeleteCart extends JFrame {

    private JTable cartTable;
    private DefaultTableModel model;
    private JTextField totalAmountField, cashField, returnCashField;

    public DeleteCart() {
        setTitle("Your Cart");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel orderByLabel = new JLabel("Order by");
        orderByLabel.setBounds(30, 20, 80, 25);
        add(orderByLabel);

        JTextField orderByField = new JTextField("Ram");
        orderByField.setBounds(100, 20, 150, 25);
        add(orderByField);

        JLabel dateLabel = new JLabel("Order Date");
        dateLabel.setBounds(500, 20, 100, 25);
        add(dateLabel);

        JTextField dateField = new JTextField("2023-04-18");
        dateField.setBounds(600, 20, 120, 25);
        add(dateField);

        JLabel cartLabel = new JLabel("CART PRODUCT :");
        cartLabel.setBounds(30, 60, 150, 25);
        add(cartLabel);

        JButton addProductBtn = new JButton("ADD PRODUCT");
        addProductBtn.setBounds(600, 60, 150, 25);
        add(addProductBtn);

        // ===== Table =====
        String[] columns = {"ID", "Product NAME", "Quantity", "Rate", "SubTotal"};
        model = new DefaultTableModel(columns, 0);
        cartTable = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(cartTable);
        scrollPane.setBounds(30, 100, 720, 200);
        add(scrollPane);

        // Sample data
        addCartItem("1", "asdf", 2, 45);
        addCartItem("2", "asvq", 1, 30);

        // ===== Total and Cash Fields =====
        JLabel totalAmtLabel = new JLabel("Total Amt:");
        totalAmtLabel.setBounds(30, 320, 80, 25);
        add(totalAmtLabel);

        totalAmountField = new JTextField("120.0");
        totalAmountField.setBounds(110, 320, 100, 25);
        add(totalAmountField);

        JLabel cashLabel = new JLabel("Cash:");
        cashLabel.setBounds(250, 320, 50, 25);
        add(cashLabel);

        cashField = new JTextField();
        cashField.setBounds(300, 320, 100, 25);
        add(cashField);

        JLabel returnCashLabel = new JLabel("Return Cash:");
        returnCashLabel.setBounds(450, 320, 100, 25);
        add(returnCashLabel);

        returnCashField = new JTextField();
        returnCashField.setBounds(550, 320, 100, 25);
        add(returnCashField);

        // ===== Buttons =====
        JButton qrBtn = new JButton("QR Code");
        qrBtn.setBounds(30, 370, 100, 30);
        add(qrBtn);

        JButton updateBtn = new JButton("Update");
        updateBtn.setBounds(300, 370, 100, 30);
        add(updateBtn);

        JButton deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(420, 370, 100, 30);
        add(deleteBtn);

        JButton purchaseBtn = new JButton("Purchase Order");
        purchaseBtn.setBounds(30, 420, 150, 30);
        add(purchaseBtn);

        JButton backBtn = new JButton("Go Back");
        backBtn.setBounds(620, 420, 100, 30);
        add(backBtn);

        // ===== Delete Button Action =====
        deleteBtn.addActionListener(e -> deleteSelectedRow());

        setVisible(true);
    }

    // Helper to add sample rows
    private void addCartItem(String id, String name, int qty, double rate) {
        double subtotal = qty * rate;
        Vector<Object> row = new Vector<>();
        row.add(id);
        row.add(name);
        row.add(qty);
        row.add(rate);
        row.add(subtotal);
        model.addRow(row);
    }

    // Delete method
    private void deleteSelectedRow() {
        int selectedRow = cartTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a product to delete!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Really want to DELETE?",
                "Delete Order",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {
            // Get product ID (for DB deletion)
            String id = model.getValueAt(selectedRow, 0).toString();

            // Remove from table
            model.removeRow(selectedRow);

            // (Optional) Delete from database
            // deleteFromDatabase(id);

            JOptionPane.showMessageDialog(this, "Product deleted successfully!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(DeleteCart::new);
    }

    // Example method if you want to connect to DB later
    /*
    private void deleteFromDatabase(String id) {
        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/your_db", "root", "password");
            PreparedStatement pst = con.prepareStatement("DELETE FROM cart WHERE id=?");
            pst.setString(1, id);
            pst.executeUpdate();
            con.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
    */
}
