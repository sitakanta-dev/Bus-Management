import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Passenger {
    private static int counter = 0;
    private final String name;
    private final String mobileNo;
    private final int age;
    private final String passengerId;
    private String busId;
    private final String dateBooked;
    private final double amount;
    private final String source;
    private final String destination;

    public Passenger() {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter Passenger details: ");

        System.out.print("Name: ");
        this.name = scan.nextLine();

        System.out.print("Mobile No: ");
        this.mobileNo = scan.nextLine();

        System.out.print("Age: ");
        this.age = scan.nextInt();
        scan.nextLine();

        System.out.print("Source: ");
        this.source = scan.nextLine();

        System.out.print("Destination: ");
        this.destination = scan.nextLine();

        counter++;
        this.passengerId = generatePassengerId(this.name, this.source, this.destination, counter);
        System.out.println("Generated Passenger ID: " + this.passengerId);

        System.out.print("Date booked (dd-mm-yyyy): ");
        this.dateBooked = scan.nextLine();

        System.out.print("Amount: ");
        this.amount = scan.nextDouble();

    }

    private String generatePassengerId(String fullName, String src, String dest, int num) {
        String srcPart = src.length() >= 3 ? src.substring(0, 3) : src;
        String destPart = dest.length() >= 3 ? dest.substring(0, 3) : dest;

        String[] nameParts = fullName.trim().split("\\s+");
        char firstInitial = nameParts[0].toUpperCase().charAt(0);
        char lastInitial = (nameParts.length > 1) ? nameParts[nameParts.length - 1].toUpperCase().charAt(0) : 'X';

        return srcPart.toUpperCase() + destPart.toUpperCase() + firstInitial + lastInitial + num;
    }

    public void saveToDatabase() {
        String url = "jdbc:mysql://localhost:3306/transport";
        String user = "root";
        String password = "Rishu230029#";

        String sql = "INSERT INTO passengers (passengerId, name, mobileNo, age, busId, dateBooked, amount, source, destination) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, this.passengerId);
            pstmt.setString(2, this.name);
            pstmt.setString(3, this.mobileNo);
            pstmt.setInt(4, this.age);
            pstmt.setString(5, this.busId);
            pstmt.setString(6, this.dateBooked);
            pstmt.setDouble(7, this.amount);
            pstmt.setString(8, this.source);
            pstmt.setString(9, this.destination);

            int rowsInserted = pstmt.executeUpdate();
            if (rowsInserted > 0) {
                System.out.println("Passenger details saved successfully in database.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public String getName() { return name; }
    public String getMobileNo() { return mobileNo; }
    public int getAge() { return age; }
    public String getPassengerId() { return passengerId; }
    public String getBusId() { return busId; }
    public String getDateBooked() { return dateBooked; }
    public double getAmount() { return amount; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }

    public void setBusId(String busId) {
        this.busId = busId;
    }
}
