package view;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AddToCart extends JFrame {
    private JTextField txtProductName, txtAvailableQty, txtWantQty, txtRate, txtTotal;
    private JButton btnAdd, btnCancel;

    public AddToCart() {
        setTitle("Add To Cart");
        setSize(350, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 2, 10, 10));

        JLabel lblName = new JLabel("Product Name:");
        JLabel lblAvailable = new JLabel("Qty Available:");
        JLabel lblWant = new JLabel("How many want?");
        JLabel lblRate = new JLabel("Per Item Rate:");
        JLabel lblTotal = new JLabel("Total Price:");

        txtProductName = new JTextField();
        txtAvailableQty = new JTextField();
        txtAvailableQty.setEditable(false);
        txtWantQty = new JTextField();
        txtRate = new JTextField();
        txtRate.setEditable(false);
        txtTotal = new JTextField();
        txtTotal.setEditable(false);

        btnAdd = new JButton("Add To Cart");
        btnCancel = new JButton("Cancel");

        add(lblName); add(txtProductName);
        add(lblAvailable); add(txtAvailableQty);
        add(lblWant); add(txtWantQty);
        add(lblRate); add(txtRate);
        add(lblTotal); add(txtTotal);
        add(btnAdd); add(btnCancel);

        // auto-calc total
        KeyAdapter calcListener = new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                calculateTotal();
            }
        };
        txtWantQty.addKeyListener(calcListener);
        txtRate.addKeyListener(calcListener);

        // add to cart button
        btnAdd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = txtProductName.getText();
                int available = Integer.parseInt(txtAvailableQty.getText());
                int want = Integer.parseInt(txtWantQty.getText());

                if (want > available) {
                    JOptionPane.showMessageDialog(null,
                        "Not enough quantity available!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(null,
                        "Successfully Added to Cart!",
                        "Message",
                        JOptionPane.INFORMATION_MESSAGE);

                    // After successful add, show order success message
                    new OrderSuccessMessage();
                }
            }
        });


        // cancel button
        btnCancel.addActionListener(e -> dispose());

        setVisible(true);
    }

    private void handleAddToCart() {
        String name = txtProductName.getText().trim();
        String availableStr = txtAvailableQty.getText().trim();
        String wantStr = txtWantQty.getText().trim();
        String rateStr = txtRate.getText().trim();

        if (name.isEmpty() || availableStr.isEmpty() || wantStr.isEmpty() || rateStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int available = Integer.parseInt(availableStr);
            int want = Integer.parseInt(wantStr);
            int rate = Integer.parseInt(rateStr);

            if (want > available) {
                JOptionPane.showMessageDialog(this, "Not enough quantity available!", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                int total = want * rate;
                txtTotal.setText(String.valueOf(total));

                //  Connect to controller or DB here
                JOptionPane.showMessageDialog(this, "Successfully Added to Cart!", "Message", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter valid numeric values!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void calculateTotal() {
        try {
            int qty = Integer.parseInt(txtWantQty.getText());
            int rate = Integer.parseInt(txtRate.getText());
            txtTotal.setText(String.valueOf(qty * rate));
        } catch (Exception ex) {
            txtTotal.setText("");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AddToCart::new);
    }
}
