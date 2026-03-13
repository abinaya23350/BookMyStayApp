import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

// Custom Exception for invalid booking
class InvalidBookingException extends Exception {
    public InvalidBookingException(String message) {
        super(message);
    }
}

public class ErrorHandlingValidation {

    // Room inventory
    static Map<String, Integer> inventory = new HashMap<>();

    // Initialize inventory
    static {
        inventory.put("Single", 3);
        inventory.put("Double", 2);
        inventory.put("Suite", 1);
    }

    // Method to validate and book room
    public static void bookRoom(String roomType) throws InvalidBookingException {

        // Validate room type
        if (!inventory.containsKey(roomType)) {
            throw new InvalidBookingException("Invalid room type selected.");
        }

        int roomsAvailable = inventory.get(roomType);

        // Check room availability
        if (roomsAvailable <= 0) {
            throw new InvalidBookingException("No rooms available for " + roomType);
        }

        // Update inventory
        inventory.put(roomType, roomsAvailable - 1);

        System.out.println("Booking successful for " + roomType + " room.");
        System.out.println("Remaining rooms: " + inventory.get(roomType));
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Available room types: Single, Double, Suite");
        System.out.print("Enter room type to book: ");

        String roomType = sc.nextLine();

        try {
            bookRoom(roomType);
        } catch (InvalidBookingException e) {
            System.out.println("Booking Failed: " + e.getMessage());
        }

        System.out.println("System running safely after validation.");
    }
}
