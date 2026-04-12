import java.io.*;
import java.util.*;

/**
 * BookMyStayApp
 * Use Case 12: Data Persistence & System Recovery
 * 
 * Demonstrates saving and restoring system state using serialization.
 * 
 * @author Aditya
 * @version 12.0
 */

// ---------------- INVENTORY ----------------
class RoomInventory implements Serializable {
    private static final long serialVersionUID = 1L;

    HashMap<String, Integer> inventory = new HashMap<>();

    public RoomInventory() {
        inventory.put("Single Room", 2);
        inventory.put("Double Room", 1);
    }

    public void display() {
        System.out.println("\n--- Inventory ---");
        for (var e : inventory.entrySet()) {
            System.out.println(e.getKey() + " → " + e.getValue());
        }
    }
}

// ---------------- BOOKING HISTORY ----------------
class BookingHistory implements Serializable {
    private static final long serialVersionUID = 1L;

    List<String> bookings = new ArrayList<>();

    public void add(String booking) {
        bookings.add(booking);
    }

    public void display() {
        System.out.println("\n--- Booking History ---");
        for (String b : bookings) {
            System.out.println(b);
        }
    }
}

// ---------------- PERSISTENCE SERVICE ----------------
class PersistenceService {

    private static final String FILE_NAME = "data.ser";

    // Save state
    public static void save(RoomInventory inventory, BookingHistory history) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            out.writeObject(inventory);
            out.writeObject(history);
            System.out.println("\nData saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    // Load state
    public static Object[] load() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            RoomInventory inventory = (RoomInventory) in.readObject();
            BookingHistory history = (BookingHistory) in.readObject();
            System.out.println("\nData loaded successfully.");
            return new Object[]{inventory, history};
        } catch (Exception e) {
            System.out.println("\nNo previous data found. Starting fresh.");
            return null;
        }
    }
}

// ---------------- MAIN ----------------
public class BookMyStayApp {

    public static void main(String[] args) {

        System.out.println("===== Book My Stay App v12.0 =====");

        RoomInventory inventory;
        BookingHistory history;

        // Try loading previous state
        Object[] data = PersistenceService.load();

        if (data != null) {
            inventory = (RoomInventory) data[0];
            history = (BookingHistory) data[1];
        } else {
            inventory = new RoomInventory();
            history = new BookingHistory();
        }

        // Simulate new booking
        history.add("Aditya booked Single Room");
        inventory.inventory.put("Single Room", inventory.inventory.get("Single Room") - 1);

        // Display current state
        inventory.display();
        history.display();

        // Save state before exit
        PersistenceService.save(inventory, history);

        System.out.println("\nApplication Terminated.");
    }
}