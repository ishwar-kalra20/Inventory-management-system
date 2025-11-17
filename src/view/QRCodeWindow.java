package view;

import javax.swing.*;
import java.awt.*;
import java.util.Timer;
import java.util.TimerTask;

public class QRCodeWindow extends JFrame {

    public QRCodeWindow() {
        setTitle("Online Payment - GPay");
        setSize(350, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(Color.WHITE);

        // ====== Title ======
        JLabel lblTitle = new JLabel("G Pay", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 28));
        lblTitle.setForeground(new Color(66, 133, 244));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));
        add(lblTitle, BorderLayout.NORTH);

        // ====== QR Code ======
        String qrPath = "src/images/QRCode.jpeg"; // relative path
        ImageIcon qrIcon = new ImageIcon(qrPath);
        Image img = qrIcon.getImage().getScaledInstance(230, 230, Image.SCALE_SMOOTH);
        JLabel lblQR = new JLabel(new ImageIcon(img), SwingConstants.CENTER);
        lblQR.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(lblQR, BorderLayout.CENTER);

        // ====== Bottom Text ======
        JLabel lblText = new JLabel("SCAN TO PAY", SwingConstants.CENTER);
        lblText.setFont(new Font("Arial", Font.BOLD, 16));
        lblText.setForeground(Color.DARK_GRAY);
        lblText.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(lblText, BorderLayout.SOUTH);

        setVisible(true);

        // ====== Simulate Payment Success After 8 Seconds ======
        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                dispose(); // close QR window
                SwingUtilities.invokeLater(() -> {
                    OrderSuccessMessage.showSuccessMessage(); // show success popup
                });
            }
        }, 8000); // 8 seconds delay
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(QRCodeWindow::new);
    }
}
