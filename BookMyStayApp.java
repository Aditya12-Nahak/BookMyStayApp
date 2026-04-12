import java.util.*;

/**
 * BookMyStayApp
 * Use Case 10: Booking Cancellation & Inventory Rollback
 * 
 * Demonstrates safe cancellation using Stack (LIFO)
 * and restoring inventory consistently.
 * 
 * @author Aditya
 * @version 10.0
 */

// ---------------- RESERVATION ----------------
class Reservation {
    String guestName;
    String roomType;
    String roomId;

    Reservation(String guestName, String roomType, String roomId) {
        this.guestName = guestName;
        this.roomType = roomType;
        this.roomId = roomId;
    }
}

// ---------------- INVENTORY ----------------
class RoomInventory {
    private HashMap<String, Integer> inventory = new HashMap<>();

    public RoomInventory() {
        inventory.put("Single Room", 1);
        inventory.put("Double Room", 1);
    }

    public void increment(String roomType) {
        inventory.put(roomType, inventory.get(roomType) + 1);
    }

    public void display() {
        System.out.println("\n--- Inventory ---");
        for (var e : inventory.entrySet()) {
            System.out.println(e.getKey() + " → " + e.getValue());
        }
    }
}

// ---------------- CANCELLATION SERVICE ----------------
class CancellationService {

    private Stack<String> rollbackStack = new Stack<>();
    private Map<String, Reservation> activeBookings = new HashMap<>();

    // Add booking (simulate confirmed booking)
    public void addBooking(Reservation r) {
        activeBookings.put(r.roomId, r);
    }

    // Cancel booking
    public void cancel(String roomId, RoomInventory inventory) {

        if (!activeBookings.containsKey(roomId)) {
            System.out.println("Cancellation Failed → Invalid or already cancelled ID: " + roomId);
            return;
        }

        Reservation r = activeBookings.get(roomId);

        // Push to stack (for rollback tracking)
        rollbackStack.push(roomId);

        // Restore inventory
        inventory.increment(r.roomType);

        // Remove booking
        activeBookings.remove(roomId);

        System.out.println("Cancelled → Room ID: " + roomId + " | Restored: " + r.roomType);
    }

    // Show rollback stack
    public void showRollback() {
        System.out.println("\n--- Rollback Stack (LIFO) ---");
        for (String id : rollbackStack) {
            System.out.println(id);
        }
    }
}

// ---------------- MAIN ----------------
public class BookMyStayApp {

    public static void main(String[] args) {

        System.out.println("===== Book My Stay App v10.0 =====");

        RoomInventory inventory = new RoomInventory();
        CancellationService service = new CancellationService();

        // Simulated confirmed bookings (from UC6)
        Reservation r1 = new Reservation("Aditya", "Single Room", "SI_1111");
        Reservation r2 = new Reservation("Rahul", "Double Room", "DO_2222");

        service.addBooking(r1);
        service.addBooking(r2);

        // Cancel bookings
        service.cancel("SI_1111", inventory);
        service.cancel("SI_1111", inventory); // duplicate (should fail)
        service.cancel("DO_2222", inventory);

        // Show rollback
        service.showRollback();

        // Final inventory
        inventory.display();

        System.out.println("\nApplication Terminated.");
    }
}