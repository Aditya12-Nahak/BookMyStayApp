import java.util.*;

/**
 * BookMyStayApp
 * Use Case 8: Booking History & Reporting
 * 
 * Demonstrates:
 * - Storing confirmed bookings
 * - Generating reports
 * - Maintaining chronological order
 * 
 * @author Aditya
 * @version 8.0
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

    void display() {
        System.out.println("Guest: " + guestName +
                " | Room: " + roomType +
                " | ID: " + roomId);
    }
}

// ---------------- BOOKING HISTORY ----------------
class BookingHistory {

    private List<Reservation> history = new ArrayList<>();

    // Add confirmed booking
    public void add(Reservation r) {
        history.add(r);
    }

    // Get all bookings
    public List<Reservation> getAll() {
        return history;
    }

    // Display history
    public void display() {
        System.out.println("\n--- Booking History ---");
        for (Reservation r : history) {
            r.display();
        }
    }
}

// ---------------- REPORT SERVICE ----------------
class BookingReportService {

    // Total bookings
    public void totalBookings(List<Reservation> history) {
        System.out.println("\nTotal Bookings: " + history.size());
    }

    // Count by room type
    public void bookingsByRoomType(List<Reservation> history) {

        HashMap<String, Integer> countMap = new HashMap<>();

        for (Reservation r : history) {
            countMap.put(r.roomType,
                    countMap.getOrDefault(r.roomType, 0) + 1);
        }

        System.out.println("\n--- Bookings by Room Type ---");
        for (var e : countMap.entrySet()) {
            System.out.println(e.getKey() + " → " + e.getValue());
        }
    }
}

// ---------------- MAIN ----------------
public class BookMyStayApp {

    public static void main(String[] args) {

        System.out.println("===== Book My Stay App v8.0 =====");

        BookingHistory history = new BookingHistory();

        // Simulating confirmed bookings (from UC6)
        history.add(new Reservation("Aditya", "Single Room", "SI_1234"));
        history.add(new Reservation("Rahul", "Double Room", "DO_5678"));
        history.add(new Reservation("Sneha", "Single Room", "SI_9999"));

        // Display history
        history.display();

        // Reporting
        BookingReportService report = new BookingReportService();
        report.totalBookings(history.getAll());
        report.bookingsByRoomType(history.getAll());

        System.out.println("\nApplication Terminated.");
    }
}