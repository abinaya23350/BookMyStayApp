import java.util.LinkedList;
import java.util.Queue;

// Shared booking system
class BookingSystem {

    private int availableRooms;
    private Queue<String> bookingQueue;

    public BookingSystem(int rooms) {
        availableRooms = rooms;
        bookingQueue = new LinkedList<>();
    }

    // Add booking request
    public synchronized void addBookingRequest(String guestName) {
        bookingQueue.add(guestName);
        System.out.println(guestName + " added booking request.");
    }

    // Process booking request (Critical Section)
    public synchronized void processBooking() {

        if (bookingQueue.isEmpty()) {
            return;
        }

        String guest = bookingQueue.poll();

        if (availableRooms > 0) {
            System.out.println("Allocating room to " + guest);
            availableRooms--;
            System.out.println("Rooms remaining: " + availableRooms);
        } else {
            System.out.println("No rooms available for " + guest);
        }
    }
}

// Thread representing a guest
class GuestThread extends Thread {

    private BookingSystem system;
    private String guestName;

    public GuestThread(BookingSystem system, String guestName) {
        this.system = system;
        this.guestName = guestName;
    }

    public void run() {

        system.addBookingRequest(guestName);

        try {
            Thread.sleep(100); // simulate delay
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        system.processBooking();
    }
}

public class UseCase11ConcurrentBookingSimulation {

    public static void main(String[] args) {

        BookingSystem system = new BookingSystem(3);

        // Multiple guests booking at the same time
        GuestThread g1 = new GuestThread(system, "Guest 1");
        GuestThread g2 = new GuestThread(system, "Guest 2");
        GuestThread g3 = new GuestThread(system, "Guest 3");
        GuestThread g4 = new GuestThread(system, "Guest 4");
        GuestThread g5 = new GuestThread(system, "Guest 5");

        g1.start();
        g2.start();
        g3.start();
        g4.start();
        g5.start();
    }
}
