package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Vector;

public class PurchaseHistory extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    public PurchaseHistory() {
        setTitle("Inventory Management System - Purchase History");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        // ===== TOP BUTTONS =====
        String[] btnNames = {"Add", "Search", "Update", "Delete", "Purchase", "History", "Home"};
        int x = 30;
        for (String name : btnNames) {
            JButton btn = new JButton(name);
            btn.setBounds(x, 20, 100, 30);
            add(btn);
            x += 110;

            // Link to HomeView buttons
            btn.addActionListener(new ButtonActionHandler(name));
        }

        // ===== TITLE LABEL =====
        JLabel label = new JLabel("Purchase History");
        label.setFont(new Font("Arial", Font.BOLD, 18));
        label.setBounds(370, 70, 300, 30);
        add(label);

        // ===== TABLE =====
        String[] columnNames = {"ID", "Ordered By", "Order Date", "Product Name"};
        model = new DefaultTableModel(columnNames, 0);
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(30, 120, 820, 300);
        add(scrollPane);

        // ===== LOAD DATA =====
        loadPurchaseHistory();

        setVisible(true);
    }

    private void loadPurchaseHistory() {
        try {
            //  Connect to MySQL (Update DB name & credentials)
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/inventory",
                    "root",
                    "Ishwar@12"
            );

            Statement st = con.createStatement();

            //  Adjust as per your table structure
            ResultSet rs = st.executeQuery(
                    "SELECT id, orderedBy, orderDate, pName FROM purchase_history"
            );

            // Clear table first
            model.setRowCount(0);

            // Add rows from DB
            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                row.add(rs.getInt("id"));
                row.add(rs.getString("orderedBy"));
                row.add(rs.getString("orderDate"));
                row.add(rs.getString("pName"));
                model.addRow(row);
            }

            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading history: " + e.getMessage());
        }
    }

    // ====== Button Action Handler ======
    class ButtonActionHandler implements ActionListener {
        private String buttonName;

        ButtonActionHandler(String name) {
            this.buttonName = name;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            switch (buttonName) {
                case "Add":
                    new AddProductFrame();
                    break;
                case "Delete":
                    new Delete();
                    break;
                case "Purchase":
                    new Cart("Example Product", 10, 50.0);
                    break;
                case "History":
                    new PurchaseHistory();
                    break;
                case "Home":
                    dispose(); // close current
                    new homeview();
                    break;
                default:
                    JOptionPane.showMessageDialog(null, buttonName + " button clicked!");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(PurchaseHistory::new);
    }
}
