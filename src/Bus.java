import java.sql.*;
import java.time.LocalDateTime;

public class Bus {
    private String destination;
    private String source;
    private String busNo;
    private int capacity;
    private LocalDateTime departure;
    private String busId;

    public static final String url = "jdbc:mysql://localhost:3306/transport";
    public static final String user = "root";
    public static final String pass = "Rishu230029#";

    public boolean isAvailable(String destination, String source) {
        this.destination = destination;
        this.source = source;
        boolean available = false;
        String query = "SELECT busid, bus_no, capacity, departure_time FROM buses WHERE source = ? AND destination = ?";

        try (Connection conn = DriverManager.getConnection(url, user, pass); PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, source);
            stmt.setString(2, destination);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                busId = rs.getString("busid");
                busNo = rs.getString("bus_no");
                capacity = rs.getInt("capacity");
                Timestamp ts = rs.getTimestamp("departure_time");

                if (ts != null) {
                    departure = ts.toLocalDateTime();
                    if (departure.isAfter(LocalDateTime.now())) {
                        available = true;
                        System.out.println("Fetched Bus ID from DB: " + this.busId);
                        break;
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return available;
    }

    public String getDestination() {
        return destination;
    }

    public String getSource() {
        return source;
    }

    public String getBusNo() {
        return busNo;
    }

    public int getCapacity() {
        return capacity;
    }

    public LocalDateTime getDeparture() {
        return departure;
    }

    public String getBusId() {
        return busId;
    }
}
