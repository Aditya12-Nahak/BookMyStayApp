import java.util.*;

/**
 * BookMyStayApp
 * Use Case 5: Booking Request (FIFO Queue)
 * 
 * Demonstrates fair request handling using Queue (FIFO)
 * without modifying inventory.
 * 
 * @author Aditya
 * @version 5.0
 */

// ---------------- RESERVATION ----------------
class Reservation {
    String guestName;
    String roomType;

    Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }

    void display() {
        System.out.println("Guest: " + guestName + " | Room: " + roomType);
    }
}

// ---------------- BOOKING QUEUE ----------------
class BookingQueue {
    private Queue<Reservation> queue;

    public BookingQueue() {
        queue = new LinkedList<>();
    }

    // Add booking request
    public void addRequest(Reservation reservation) {
        queue.add(reservation);
        System.out.println("Request added:");
        reservation.display();
    }

    // Show all requests (FIFO order)
    public void displayQueue() {
        System.out.println("\n--- Booking Queue (FIFO Order) ---");

        for (Reservation r : queue) {
            r.display();
        }
    }
}

// ---------------- MAIN ----------------
public class BookMyStayApp {

    public static void main(String[] args) {

        System.out.println("===== Book My Stay App v5.0 =====");

        BookingQueue bookingQueue = new BookingQueue();

        // Simulating guest requests
        bookingQueue.addRequest(new Reservation("Aditya", "Single Room"));
        bookingQueue.addRequest(new Reservation("Rahul", "Double Room"));
        bookingQueue.addRequest(new Reservation("Sneha", "Suite Room"));

        // Display queue
        bookingQueue.displayQueue();

        System.out.println("\nRequests are stored in arrival order (FIFO).");
        System.out.println("No allocation done yet.");
    }
}