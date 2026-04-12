import java.util.*;

/**
 * BookMyStayApp
 * Use Case 7: Add-On Service Selection
 * 
 * Demonstrates attaching optional services to reservations
 * without modifying booking or inventory logic.
 * 
 * @author Aditya
 * @version 7.0
 */

// ---------------- SERVICE ----------------
class Service {
    String name;
    double price;

    Service(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

// ---------------- ADD-ON SERVICE MANAGER ----------------
class AddOnServiceManager {

    // Map: ReservationID → List of Services
    private HashMap<String, List<Service>> serviceMap = new HashMap<>();

    // Add service to reservation
    public void addService(String reservationId, Service service) {
        serviceMap
            .computeIfAbsent(reservationId, k -> new ArrayList<>())
            .add(service);

        System.out.println("Added service: " + service.name +
                " to Reservation: " + reservationId);
    }

    // Calculate total cost
    public double calculateTotal(String reservationId) {
        double total = 0;

        List<Service> services = serviceMap.get(reservationId);

        if (services != null) {
            for (Service s : services) {
                total += s.price;
            }
        }

        return total;
    }

    // Display services
    public void displayServices(String reservationId) {

        System.out.println("\n--- Services for Reservation: " + reservationId + " ---");

        List<Service> services = serviceMap.get(reservationId);

        if (services == null || services.isEmpty()) {
            System.out.println("No services selected.");
            return;
        }

        for (Service s : services) {
            System.out.println(s.name + " → ₹" + s.price);
        }

        System.out.println("Total Add-On Cost: ₹" + calculateTotal(reservationId));
    }
}

// ---------------- MAIN ----------------
public class BookMyStayApp {

    public static void main(String[] args) {

        System.out.println("===== Book My Stay App v7.0 =====");

        // Example reservation IDs (from UC6)
        String r1 = "SI_1234";
        String r2 = "DO_5678";

        AddOnServiceManager manager = new AddOnServiceManager();

        // Add services
        manager.addService(r1, new Service("Breakfast", 300));
        manager.addService(r1, new Service("Airport Pickup", 800));
        manager.addService(r2, new Service("Spa", 1500));

        // Display
        manager.displayServices(r1);
        manager.displayServices(r2);

        System.out.println("\nCore booking and inventory unchanged.");
    }
}