package view;

import javax.swing.*;

public class OrderSuccessMessage {

    public OrderSuccessMessage() {
        showSuccessMessage();
    }

    public static void showSuccessMessage() {
        Object[] options = {"Yes", "Go to Cart"};

        int choice = JOptionPane.showOptionDialog(
                null,
                "Anything else you want to add in the cart?",
                "Order Successful!",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]
        );

        if (choice == JOptionPane.YES_OPTION) {
            //  Open AddToCart window
            new AddToCart();  // or new Maxitem();
        } else if (choice == JOptionPane.NO_OPTION) {
            //  Open Cart window
            new Cart("Example Product", 10, 50.0);  // replace with actual cart call
        }
    }

    // For testing
    public static void main(String[] args) {
        SwingUtilities.invokeLater(OrderSuccessMessage::new);
    }
}
