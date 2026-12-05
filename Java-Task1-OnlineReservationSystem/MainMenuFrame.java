import javax.swing.*;

public class MainMenuFrame extends JFrame {

    public MainMenuFrame() {
        setTitle("Online Reservation System - Menu");
        setSize(320, 260);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JButton bookButton = new JButton("Book Ticket");
        bookButton.setBounds(80, 30, 150, 35);
        add(bookButton);

        JButton cancelButton = new JButton("Cancel Ticket");
        cancelButton.setBounds(80, 85, 150, 35);
        add(cancelButton);

        JButton logoutButton = new JButton("Logout");
        logoutButton.setBounds(80, 140, 150, 35);
        add(logoutButton);

        bookButton.addActionListener(e -> new BookingFrame().setVisible(true));
        cancelButton.addActionListener(e -> new CancelFrame().setVisible(true));
        logoutButton.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });
    }
}