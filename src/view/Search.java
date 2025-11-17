package view;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Vector;
import controller.controller;
import java.sql.*;

public class Search extends JFrame {

    private JTextField searchField;
    private JButton searchButton;
    private JTable resultTable;
    private DefaultTableModel tableModel;

    public Search() {
        setTitle("Inventory Management System - Search");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // ===== TOP PANEL =====
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        searchField = new JTextField(25);
        searchButton = new JButton("Search");
        topPanel.add(searchField);
        topPanel.add(searchButton);

        // ===== TABLE MODEL =====
        String[] columns = {"Product Name", "Quantity", "Rate", "Edit", "Delete"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 3 || column == 4;
            }
        };

        // ===== TABLE =====
        resultTable = new JTable(tableModel);
        resultTable.setRowHeight(25);
        resultTable.getColumn("Edit").setCellRenderer(new ButtonRenderer());
        resultTable.getColumn("Edit").setCellEditor(new ButtonEditor(new JCheckBox(), "Edit"));
        resultTable.getColumn("Delete").setCellRenderer(new ButtonRenderer());
        resultTable.getColumn("Delete").setCellEditor(new ButtonEditor(new JCheckBox(), "Delete"));

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(resultTable), BorderLayout.CENTER);

        // ===== SEARCH ACTION =====
        searchButton.addActionListener(e -> performSearch(searchField.getText().trim()));

        setVisible(true);
    }

    // ===== SEARCH FUNCTION =====
    private void performSearch(String keyword) {
        tableModel.setRowCount(0);

        if (keyword.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a product name to search!");
            return;
        }

        try {
            Connection con = controller.getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM product WHERE name LIKE ?");
            ps.setString(1, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {
                found = true;
                Vector<Object> row = new Vector<>();
                row.add(rs.getString("name"));
                row.add(rs.getInt("qty"));
                row.add(rs.getInt("rate"));
                row.add("Edit");
                row.add("Delete");
                tableModel.addRow(row);
            }

            if (!found) {
                JOptionPane.showMessageDialog(this, "No product found with name: " + keyword);
            }

            con.close();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error searching product: " + ex.getMessage());
        }
    }


    // ===== Custom Renderer =====
    class ButtonRenderer extends JButton implements TableCellRenderer {
        public ButtonRenderer() { setOpaque(true); }
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                       boolean isSelected, boolean hasFocus,
                                                       int row, int column) {
            setText(value == null ? "" : value.toString());
            return this;
        }
    }

    // ===== Custom Editor =====
    class ButtonEditor extends DefaultCellEditor {
        private JButton button;
        private String label;
        private boolean clicked;
        private int row;

        public ButtonEditor(JCheckBox checkBox, String type) {
            super(checkBox);
            button = new JButton(type);
            button.addActionListener(e -> fireEditingStopped());
            this.label = type;
        }

        public Component getTableCellEditorComponent(JTable table, Object value,
                                                     boolean isSelected, int row, int col) {
            this.row = row;
            button.setText(label);
            clicked = true;
            return button;
        }

        public Object getCellEditorValue() {
            if (clicked) {
                if (label.equals("Edit")) editProduct(row);
                else if (label.equals("Delete")) deleteProduct(row);
            }
            clicked = false;
            return label;
        }
    }

    // ===== EDIT PRODUCT =====
    private void editProduct(int row) {
        String name = resultTable.getValueAt(row, 0).toString();
        String qty = resultTable.getValueAt(row, 1).toString();
        String rate = resultTable.getValueAt(row, 2).toString();

        JTextField qtyField = new JTextField(qty);
        JTextField rateField = new JTextField(rate);

        Object[] message = {
                "Product: " + name,
                "Quantity:", qtyField,
                "Rate:", rateField
        };

        if (JOptionPane.showConfirmDialog(null, message, "Edit Product", JOptionPane.OK_CANCEL_OPTION)
                == JOptionPane.OK_OPTION) {
            try (Connection con = controller.getConnection()) {
                PreparedStatement ps = con.prepareStatement("UPDATE product SET qty=?, rate=? WHERE name=?");
                ps.setInt(1, Integer.parseInt(qtyField.getText()));
                ps.setDouble(2, Double.parseDouble(rateField.getText()));
                ps.setString(3, name);
                ps.executeUpdate();
                resultTable.setValueAt(qtyField.getText(), row, 1);
                resultTable.setValueAt(rateField.getText(), row, 2);
                JOptionPane.showMessageDialog(this, "Product updated successfully!");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error updating product: " + e.getMessage());
            }
        }
    }

    // ===== DELETE PRODUCT =====
    private void deleteProduct(int row) {
        String name = resultTable.getValueAt(row, 0).toString();
        if (JOptionPane.showConfirmDialog(this, "Delete product: " + name + " ?", "Confirm Delete",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            try (Connection con = controller.getConnection()) {
                PreparedStatement ps = con.prepareStatement("DELETE FROM product WHERE name=?");
                ps.setString(1, name);
                int deleted = ps.executeUpdate();
                if (deleted > 0) {
                    ((DefaultTableModel) resultTable.getModel()).removeRow(row);
                    JOptionPane.showMessageDialog(this, "Product deleted successfully!");
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error deleting: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Search::new);
    }
}
