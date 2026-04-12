import java.util.*;

/**
 * BookMyStayApp
 * Use Case 6: Reservation Confirmation & Room Allocation
 * 
 * Demonstrates:
 * - FIFO booking processing
 * - Unique room allocation using Set
 * - Inventory synchronization
 * 
 * @author Aditya
 * @version 6.0
 */

// ---------------- RESERVATION ----------------
class Reservation {
    String guestName;
    String roomType;

    Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }
}

// ---------------- INVENTORY ----------------
class RoomInventory {
    private HashMap<String, Integer> inventory;

    public RoomInventory() {
        inventory = new HashMap<>();
        inventory.put("Single Room", 2);
        inventory.put("Double Room", 2);
        inventory.put("Suite Room", 1);
    }

    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }

    public void decrement(String roomType) {
        inventory.put(roomType, inventory.get(roomType) - 1);
    }

    public void display() {
        System.out.println("\n--- Inventory ---");
        for (var e : inventory.entrySet()) {
            System.out.println(e.getKey() + " → " + e.getValue());
        }
    }
}

// ---------------- BOOKING QUEUE ----------------
class BookingQueue {
    Queue<Reservation> queue = new LinkedList<>();

    public void add(Reservation r) {
        queue.add(r);
    }

    public Reservation getNext() {
        return queue.poll();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }
}

// ---------------- BOOKING SERVICE ----------------
class BookingService {

    // Map: RoomType → Set of allocated room IDs
    private HashMap<String, Set<String>> allocatedRooms = new HashMap<>();

    // Global set to ensure uniqueness
    private Set<String> allRoomIds = new HashSet<>();

    public void processBookings(BookingQueue queue, RoomInventory inventory) {

        System.out.println("\n--- Processing Bookings ---");

        while (!queue.isEmpty()) {

            Reservation r = queue.getNext();

            int available = inventory.getAvailability(r.roomType);

            if (available > 0) {

                // Generate unique room ID
                String roomId = generateRoomId(r.roomType);

                // Ensure uniqueness
                while (allRoomIds.contains(roomId)) {
                    roomId = generateRoomId(r.roomType);
                }

                allRoomIds.add(roomId);

                // Store allocation
                allocatedRooms
                    .computeIfAbsent(r.roomType, k -> new HashSet<>())
                    .add(roomId);

                // Update inventory
                inventory.decrement(r.roomType);

                // Confirm booking
                System.out.println("Booking Confirmed → Guest: " + r.guestName +
                        " | Room: " + r.roomType +
                        " | Room ID: " + roomId);

            } else {
                System.out.println("Booking Failed → " + r.guestName +
                        " | No rooms available for " + r.roomType);
            }
        }
    }

    private String generateRoomId(String roomType) {
        return roomType.substring(0, 2).toUpperCase() + "_" + UUID.randomUUID().toString().substring(0, 4);
    }
}

// ---------------- MAIN ----------------
public class BookMyStayApp {

    public static void main(String[] args) {

        System.out.println("===== Book My Stay App v6.0 =====");

        // Inventory
        RoomInventory inventory = new RoomInventory();

        // Queue
        BookingQueue queue = new BookingQueue();

        // Add requests (FIFO)
        queue.add(new Reservation("Aditya", "Single Room"));
        queue.add(new Reservation("Rahul", "Single Room"));
        queue.add(new Reservation("Sneha", "Single Room")); // should fail (only 2)
        queue.add(new Reservation("Amit", "Suite Room"));

        // Process
        BookingService service = new BookingService();
        service.processBookings(queue, inventory);

        // Final inventory
        inventory.display();

        System.out.println("\nApplication Terminated.");
    }
}