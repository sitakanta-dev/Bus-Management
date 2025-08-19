import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) {
        System.out.println("Enter destination and current location (e.g., Bhubaneswar Puri):");

        try (BufferedReader bf = new BufferedReader(new InputStreamReader(System.in))) {
            String line = bf.readLine();
            String[] locations = line.split("\\s+");

            if (locations.length < 2) {
                System.out.println("Please provide both source and destination.");
                return;
            }

            String destination = locations[0];
            String source = locations[1];

            Bus bus = new Bus();

            if (bus.isAvailable(destination, source)) {
                Passenger passenger = new Passenger();
                passenger.setBusId(bus.getBusId());
                passenger.saveToDatabase();
                System.out.println("\n--- Booking Summary ---");
                System.out.println("Passenger ID: " + passenger.getPassengerId());
                System.out.println("Name: " + passenger.getName());
                System.out.println("Mobile: " + passenger.getMobileNo());
                System.out.println("Age: " + passenger.getAge());
                System.out.println("Source: " + passenger.getSource());
                System.out.println("Destination: " + passenger.getDestination());
                System.out.println("Bus ID: " + passenger.getBusId());
                System.out.println("Date Booked: " + passenger.getDateBooked());
                System.out.println("Amount: " + passenger.getAmount());
                System.out.println("-----------------------");
            } else {
                System.out.println("No bus available for this route right now.");
            }

        } catch (IOException e) {
            System.out.println("Error reading input: " + e.getMessage());
        }
    }
}
