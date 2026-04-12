import java.util.*;

/**
 * BookMyStayApp
 * Use Case 9: Error Handling & Validation
 * 
 * Demonstrates validation, custom exceptions,
 * and safe system behavior.
 * 
 * @author Aditya
 * @version 9.0
 */

// ---------------- CUSTOM EXCEPTION ----------------
class InvalidBookingException extends Exception {
    public InvalidBookingException(String message) {
        super(message);
    }
}

// ---------------- VALIDATOR ----------------
class BookingValidator {

    private static final Set<String> validRoomTypes =
            new HashSet<>(Arrays.asList("Single Room", "Double Room", "Suite Room"));

    // Validate booking
    public static void validate(String guestName, String roomType, int available)
            throws InvalidBookingException {

        if (guestName == null || guestName.isEmpty()) {
            throw new InvalidBookingException("Guest name cannot be empty.");
        }

        if (!validRoomTypes.contains(roomType)) {
            throw new InvalidBookingException("Invalid room type: " + roomType);
        }

        if (available <= 0) {
            throw new InvalidBookingException("No rooms available for " + roomType);
        }
    }
}

// ---------------- INVENTORY ----------------
class RoomInventory {

    private HashMap<String, Integer> inventory = new HashMap<>();

    public RoomInventory() {
        inventory.put("Single Room", 1);
        inventory.put("Double Room", 1);
        inventory.put("Suite Room", 0);
    }

    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }

    public void decrement(String roomType) {
        int current = inventory.get(roomType);

        if (current <= 0) {
            System.out.println("Error: Cannot decrement. No rooms left.");
            return;
        }

        inventory.put(roomType, current - 1);
    }
}

// ---------------- MAIN ----------------
public class BookMyStayApp {

    public static void main(String[] args) {

        System.out.println("===== Book My Stay App v9.0 =====");

        RoomInventory inventory = new RoomInventory();

        // Test cases (valid + invalid)
        processBooking("Aditya", "Single Room", inventory);
        processBooking("", "Double Room", inventory);          // invalid name
        processBooking("Rahul", "Luxury Room", inventory);     // invalid type
        processBooking("Sneha", "Suite Room", inventory);      // no availability

        System.out.println("\nApplication continues safely...");
    }

    // Booking flow with validation
    public static void processBooking(String name, String roomType, RoomInventory inventory) {

        try {
            int available = inventory.getAvailability(roomType);

            // Validate first (fail-fast)
            BookingValidator.validate(name, roomType, available);

            // If valid → proceed
            inventory.decrement(roomType);

            System.out.println("Booking successful → " + name + " | " + roomType);

        } catch (InvalidBookingException e) {
            System.out.println("Booking Failed → " + e.getMessage());
        }
    }
}