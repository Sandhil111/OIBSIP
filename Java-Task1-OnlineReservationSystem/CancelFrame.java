import javax.swing.*;

public class CancelFrame extends JFrame {

    private JTextField pnrField;
    private JTextArea detailsArea;
    private JButton cancelButton;
    private ReservationDAO dao = new ReservationDAO();
    private Reservation currentReservation = null;

    public CancelFrame() {
        setTitle("Cancel Ticket");
        setSize(400, 380);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel pnrLabel = new JLabel("PNR Number:");
        pnrLabel.setBounds(30, 30, 90, 25);
        add(pnrLabel);

        pnrField = new JTextField();
        pnrField.setBounds(125, 30, 130, 25);
        add(pnrField);

        JButton fetchButton = new JButton("Fetch");
        fetchButton.setBounds(265, 30, 80, 25);
        add(fetchButton);

        detailsArea = new JTextArea();
        detailsArea.setEditable(false);
        detailsArea.setBounds(30, 75, 320, 190);
        add(detailsArea);

        cancelButton = new JButton("Cancel Ticket");
        cancelButton.setBounds(120, 285, 140, 30);
        cancelButton.setEnabled(false);
        add(cancelButton);

        fetchButton.addActionListener(e -> handleFetch());
        cancelButton.addActionListener(e -> handleCancel());
    }

    private void handleFetch() {
        String pnrText = pnrField.getText().trim();

        if (pnrText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a PNR number.");
            return;
        }

        int pnr;
        try {
            pnr = Integer.parseInt(pnrText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "PNR must be a number.");
            return;
        }

        Reservation r = dao.getReservation(pnr);

        if (r == null) {
            currentReservation = null;
            detailsArea.setText("");
            cancelButton.setEnabled(false);
            JOptionPane.showMessageDialog(this, "No booking found for PNR " + pnr + ".");
            return;
        }

        currentReservation = r;
        detailsArea.setText(
                "PNR: " + r.getPnr() + "\n"
                + "Passenger: " + r.getPassengerName() + "\n"
                + "Train: " + r.getTrainNumber() + " - " + r.getTrainName() + "\n"
                + "Class: " + r.getClassType() + "\n"
                + "Date: " + r.getJourneyDate() + "\n"
                + "From: " + r.getSource() + "\n"
                + "To: " + r.getDestination());
        cancelButton.setEnabled(true);
    }

    private void handleCancel() {
        if (currentReservation == null) {
            return;
        }

        int choice = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to cancel PNR " + currentReservation.getPnr() + "?",
                "Confirm Cancellation",
                JOptionPane.YES_NO_OPTION);

        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        if (dao.cancelReservation(currentReservation.getPnr())) {
            JOptionPane.showMessageDialog(this, "Ticket cancelled successfully.");
            currentReservation = null;
            detailsArea.setText("");
            pnrField.setText("");
            cancelButton.setEnabled(false);
        } else {
            JOptionPane.showMessageDialog(this, "Cancellation failed. Please try again.");
        }
    }
}