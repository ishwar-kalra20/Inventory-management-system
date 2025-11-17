package view;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Vector;

public class Delete extends JFrame {

    private JTable productTable;
    private DefaultTableModel tableModel;
    private Connection con;
    private PreparedStatement ps;

    public Delete() {
        setTitle("Inventory Management System - Delete Product");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel titleLabel = new JLabel("SEARCH RESULT", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(titleLabel, BorderLayout.NORTH);

        // ===== TABLE MODEL =====
        String[] columns = {"ID", "Product Name", "Quantity", "Rate", "Delete"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 4; // Only Delete column editable
            }
        };

        // ===== TABLE =====
        productTable = new JTable(tableModel);
        productTable.setRowHeight(25);

        // Button renderer and editor for Delete column
        productTable.getColumn("Delete").setCellRenderer(new ButtonRenderer());
        productTable.getColumn("Delete").setCellEditor(new ButtonEditor(new JCheckBox()));

        JScrollPane scrollPane = new JScrollPane(productTable);
        add(scrollPane, BorderLayout.CENTER);

        // ===== CONNECT TO DATABASE =====
        connect();

        // ===== LOAD DATA FROM DB =====
        loadProducts();

        setVisible(true);
    }

    // ===== DATABASE CONNECTION =====
    private void connect() {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/inventory", "root", "Ishwar@12");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "DB Connection Error: " + e.getMessage());
        }
    }

    // ===== LOAD PRODUCTS =====
    private void loadProducts() {
        try {
            tableModel.setRowCount(0);
            ps = con.prepareStatement("SELECT * FROM product");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                row.add(rs.getInt("id"));
                row.add(rs.getString("name"));
                row.add(rs.getInt("qty"));
                row.add(rs.getDouble("rate"));
                row.add("Delete");
                tableModel.addRow(row);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading data: " + e.getMessage());
        }
    }

    // ===== DELETE PRODUCT FROM DB =====
    private void deleteFromDatabase(int id) {
        try {
            ps = con.prepareStatement("DELETE FROM product WHERE id = ?");
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error deleting: " + e.getMessage());
        }
    }

    // ===== Renderer for button =====
    class ButtonRenderer extends JButton implements TableCellRenderer {
        public ButtonRenderer() {
            setOpaque(true);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                       boolean isSelected, boolean hasFocus,
                                                       int row, int column) {
            setText((value == null) ? "" : value.toString());
            return this;
        }
    }

    // ===== Editor for delete button =====
    class ButtonEditor extends DefaultCellEditor {
        private JButton button;
        private boolean clicked;
        private int row;

        public ButtonEditor(JCheckBox checkBox) {
            super(checkBox);
            button = new JButton();
            button.setOpaque(true);

            button.addActionListener(e -> fireEditingStopped());
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value,
                                                     boolean isSelected, int row, int col) {
            button.setText("Delete");
            this.row = row;
            clicked = true;
            return button;
        }

        @Override
        public Object getCellEditorValue() {
            if (clicked) {
                int confirm = JOptionPane.showConfirmDialog(
                        Delete.this,
                        "Would you like to delete this Product?",
                        "Warning",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE);

                if (confirm == JOptionPane.YES_OPTION) {
                    int id = (int) productTable.getValueAt(row, 0);
                    deleteFromDatabase(id); // delete from DB
                    tableModel.removeRow(row); // remove from table
                    JOptionPane.showMessageDialog(Delete.this,
                            "Product deleted successfully!");
                }
            }
            clicked = false;
            return "Delete";
        }

        @Override
        public boolean stopCellEditing() {
            clicked = false;
            return super.stopCellEditing();
        }

        @Override
        protected void fireEditingStopped() {
            super.fireEditingStopped();
        }
    }

    // ===== MAIN =====
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Delete::new);
    }
}
