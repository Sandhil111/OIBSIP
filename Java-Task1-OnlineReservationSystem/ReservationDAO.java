  import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ReservationDAO {

    // Returns true if username and password match a row in the users table
    public boolean login(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Returns the train name for a train number, or null if the train doesn't exist
    public String getTrainName(int trainNumber) {
        String sql = "SELECT train_name FROM trains WHERE train_number = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, trainNumber);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getString("train_name");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    // Saves a booking and returns the generated PNR (or -1 if it failed)
    public int bookTicket(Reservation r) {
        String sql = "INSERT INTO reservations (passenger_name, train_number, class_type, journey_date, source, destination) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, r.getPassengerName());
            ps.setInt(2, r.getTrainNumber());
            ps.setString(3, r.getClassType());
            ps.setDate(4, java.sql.Date.valueOf(r.getJourneyDate()));
            ps.setString(5, r.getSource());
            ps.setString(6, r.getDestination());

            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) {
                return keys.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    // Finds a booking by PNR (or returns null if not found)
    public Reservation getReservation(int pnr) {
        String sql = "SELECT r.pnr, r.passenger_name, r.train_number, t.train_name, r.class_type, r.journey_date, r.source, r.destination "
                   + "FROM reservations r JOIN trains t ON r.train_number = t.train_number "
                   + "WHERE r.pnr = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, pnr);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Reservation(
                        rs.getInt("pnr"),
                        rs.getString("passenger_name"),
                        rs.getInt("train_number"),
                        rs.getString("train_name"),
                        rs.getString("class_type"),
                        rs.getDate("journey_date").toString(),
                        rs.getString("source"),
                        rs.getString("destination"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Deletes a booking. Returns true if a row was deleted
    public boolean cancelReservation(int pnr) {
        String sql = "DELETE FROM reservations WHERE pnr = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, pnr);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}