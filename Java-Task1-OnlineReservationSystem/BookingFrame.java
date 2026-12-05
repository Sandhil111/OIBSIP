import javax.swing.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class BookingFrame extends JFrame {

    private JTextField nameField, trainNumberField, trainNameField;
    private JTextField dateField, sourceField, destinationField;
    private JComboBox<String> classBox;
    private ReservationDAO dao = new ReservationDAO();

    public BookingFrame() {
        setTitle("Book Ticket");
        setSize(400, 440);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        addLabel("Passenger Name:", 30);
        nameField = addTextField(30);

        addLabel("Train Number:", 70);
        trainNumberField = addTextField(70);

        addLabel("Train Name:", 110);
        trainNameField = addTextField(110);
        trainNameField.setEditable(false);

        addLabel("Class:", 150);
        classBox = new JComboBox<>(new String[]{"Sleeper", "3AC", "2AC", "1AC"});
        classBox.setBounds(150, 150, 200, 25);
        add(classBox);

        addLabel("Date (yyyy-MM-dd):", 190);
        dateField = addTextField(190);

        addLabel("From:", 230);
        sourceField = addTextField(230);

        addLabel("To:", 270);
        destinationField = addTextField(270);

        JButton bookButton = new JButton("Book");
        bookButton.setBounds(150, 320, 100, 30);
        add(bookButton);

        // When the user leaves the train number box, fill in the train name
        trainNumberField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                fillTrainName();
            }
        });

        bookButton.addActionListener(e -> handleBooking());
    }

    private void addLabel(String text, int y) {
        JLabel label = new JLabel(text);
        label.setBounds(30, y, 120, 25);
        add(label);
    }

    private JTextField addTextField(int y) {
        JTextField field = new JTextField();
        field.setBounds(150, y, 200, 25);
        add(field);
        return field;
    }

    private void fillTrainName() {
        try {
            int number = Integer.parseInt(trainNumberField.getText().trim());
            String name = dao.getTrainName(number);
            trainNameField.setText(name != null ? name : "Train not found");
        } catch (NumberFormatException ex) {
            trainNameField.setText("");
        }
    }

    private void handleBooking() {
        String name = nameField.getText().trim();
        String trainText = trainNumberField.getText().trim();
        String classType = (String) classBox.getSelectedItem();
        String date = dateField.getText().trim();
        String source = sourceField.getText().trim();
        String destination = destinationField.getText().trim();

        // 1. No empty fields
        if (name.isEmpty() || trainText.isEmpty() || date.isEmpty()
                || source.isEmpty() || destination.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            return;
        }

        // 2. Train number must be numeric
        int trainNumber;
        try {
            trainNumber = Integer.parseInt(trainText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Train number must be a number.");
            return;
        }

        // 3. Date must be in yyyy-MM-dd format
        try {
            LocalDate.parse(date);
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Date must be in yyyy-MM-dd format, e.g. 2026-12-20.");
            return;
        }

        // 4. Train must exist
        String trainName = dao.getTrainName(trainNumber);
        if (trainName == null) {
            JOptionPane.showMessageDialog(this, "Train not found.");
            return;
        }

        // 5. Save the booking
        Reservation r = new Reservation(0, name, trainNumber, trainName, classType, date, source, destination);
        int pnr = dao.bookTicket(r);

        if (pnr == -1) {
            JOptionPane.showMessageDialog(this, "Booking failed. Please try again.");
            return;
        }

        JOptionPane.showMessageDialog(this,
                "Booking confirmed!\n\n"
                + "PNR: " + pnr + "\n"
                + "Passenger: " + name + "\n"
                + "Train: " + trainNumber + " - " + trainName + "\n"
                + "Class: " + classType + "\n"
                + "Date: " + date + "\n"
                + "From: " + source + "  To: " + destination);

        clearFields();
    }

    private void clearFields() {
        nameField.setText("");
        trainNumberField.setText("");
        trainNameField.setText("");
        dateField.setText("");
        sourceField.setText("");
        destinationField.setText("");
        classBox.setSelectedIndex(0);
    }
}