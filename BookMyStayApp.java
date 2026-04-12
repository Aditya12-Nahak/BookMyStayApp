import java.util.*;

/**
 * BookMyStayApp
 * Use Case 11: Concurrent Booking Simulation (Thread Safety)
 * 
 * Demonstrates thread-safe booking using synchronization.
 * 
 * @author Aditya
 * @version 11.0
 */

// ---------------- INVENTORY ----------------
class RoomInventory {
    private Map<String, Integer> inventory = new HashMap<>();

    public RoomInventory() {
        inventory.put("Single Room", 1);
        inventory.put("Double Room", 1);
    }

    // synchronized → critical section
    public synchronized boolean bookRoom(String roomType, String guest) {

        int available = inventory.getOrDefault(roomType, 0);

        if (available > 0) {
            System.out.println(Thread.currentThread().getName() +
                    " booking for " + guest);

            inventory.put(roomType, available - 1);

            System.out.println("Booking SUCCESS → " + guest +
                    " got " + roomType);

            return true;
        } else {
            System.out.println("Booking FAILED → " + guest +
                    " no rooms available for " + roomType);
            return false;
        }
    }

    public void display() {
        System.out.println("\nFinal Inventory:");
        for (var e : inventory.entrySet()) {
            System.out.println(e.getKey() + " → " + e.getValue());
        }
    }
}

// ---------------- BOOKING TASK (THREAD) ----------------
class BookingTask implements Runnable {

    private RoomInventory inventory;
    private String guestName;
    private String roomType;

    BookingTask(RoomInventory inventory, String guestName, String roomType) {
        this.inventory = inventory;
        this.guestName = guestName;
        this.roomType = roomType;
    }

    @Override
    public void run() {
        inventory.bookRoom(roomType, guestName);
    }
}

// ---------------- MAIN ----------------
public class BookMyStayApp {

    public static void main(String[] args) {

        System.out.println("===== Book My Stay App v11.0 =====");

        RoomInventory inventory = new RoomInventory();

        // Simulating concurrent users
        Thread t1 = new Thread(new BookingTask(inventory, "Aditya", "Single Room"));
        Thread t2 = new Thread(new BookingTask(inventory, "Rahul", "Single Room"));
        Thread t3 = new Thread(new BookingTask(inventory, "Sneha", "Double Room"));
        Thread t4 = new Thread(new BookingTask(inventory, "Amit", "Double Room"));

        // Start threads (concurrent execution)
        t1.start();
        t2.start();
        t3.start();
        t4.start();

        // Wait for all threads
        try {
            t1.join();
            t2.join();
            t3.join();
            t4.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Final state
        inventory.display();

        System.out.println("\nThread-safe booking completed.");
    }
}