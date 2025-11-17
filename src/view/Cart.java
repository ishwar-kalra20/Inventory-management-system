package view;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

	public class Cart extends JFrame {

	    private JTextField productNameField, qtyWantField, rateField, totalField;
	    private JLabel qtyAvailableLabel;
	    private JButton addToCartButton, cancelButton;

	    private int qtyAvailable ; // example: you can fetch from DB

	    public Cart(String productName, int qtyAvailable, double rate) {
	        this.qtyAvailable = qtyAvailable;

	        setTitle("Add To Cart");
	        setSize(400, 350);
	        setLocationRelativeTo(null);
	        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
	        setLayout(new GridBagLayout());

	        GridBagConstraints gbc = new GridBagConstraints();
	        gbc.insets = new Insets(10, 10, 10, 10);
	        gbc.fill = GridBagConstraints.HORIZONTAL;

	        JLabel nameLabel = new JLabel("Product Name:");
	        productNameField = new JTextField(productName);
	        productNameField.setEditable(false);

	        JLabel qtyAvailLabel = new JLabel("Qty Available " + qtyAvailable + ". How many want?");
	        qtyWantField = new JTextField();

	        JLabel rateLabel = new JLabel("Per Product Rate:");
	        rateField = new JTextField(String.valueOf(rate));
	        rateField.setEditable(false);

	        JLabel totalLabel = new JLabel("Total Price:");
	        totalField = new JTextField();
	        totalField.setEditable(false);

	        addToCartButton = new JButton("Add To Cart");
	        cancelButton = new JButton("Cancel");

	        // Auto-calculate total price
	        qtyWantField.addKeyListener(new KeyAdapter() {
	            public void keyReleased(KeyEvent e) {
	                try {
	                    int qty = Integer.parseInt(qtyWantField.getText());
	                    double price = Double.parseDouble(rateField.getText());

	                    if (qty > qtyAvailable) {
	                        JOptionPane.showMessageDialog(Cart.this,
	                                "Quantity exceeds available stock!",
	                                "Warning", JOptionPane.WARNING_MESSAGE);
	                        totalField.setText("");
	                        return;
	                    }
	                    totalField.setText(String.valueOf(qty * price));
	                } catch (NumberFormatException ex) {
	                    totalField.setText("");
	                }
	            }
	        });

	        // Add to Cart button
	        addToCartButton.addActionListener(e -> {
	            String qtyWant = qtyWantField.getText();
	            String total = totalField.getText();

	            if (qtyWant.isEmpty() || total.isEmpty()) {
	                JOptionPane.showMessageDialog(this, "Please enter valid quantity!", "Error", JOptionPane.ERROR_MESSAGE);
	                return;
	            }

	            JOptionPane.showMessageDialog(this, "Item added to cart successfully!");
	            //  Add your DB insert or cart list code here
	            dispose();
	        });

	        // Cancel button
	        cancelButton.addActionListener(e -> dispose());

	        // Add components
	        gbc.gridx = 0; gbc.gridy = 0; add(nameLabel, gbc);
	        gbc.gridx = 1; add(productNameField, gbc);

	        gbc.gridx = 0; gbc.gridy = 1; add(qtyAvailLabel, gbc);
	        gbc.gridx = 1; add(qtyWantField, gbc);

	        gbc.gridx = 0; gbc.gridy = 2; add(rateLabel, gbc);
	        gbc.gridx = 1; add(rateField, gbc);

	        gbc.gridx = 0; gbc.gridy = 3; add(totalLabel, gbc);
	        gbc.gridx = 1; add(totalField, gbc);

	        gbc.gridx = 0; gbc.gridy = 4; add(addToCartButton, gbc);
	        gbc.gridx = 1; add(cancelButton, gbc);

	        setVisible(true);
	    }

	    public static void main(String[] args) {
	        SwingUtilities.invokeLater(() -> new Cart("asdf", 2, 45));
	    }
	}

