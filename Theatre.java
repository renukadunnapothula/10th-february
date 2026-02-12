import java.util.ArrayList;
import java.util.List;

public class Theatre {

    private int totalSeats;
    private List<Booking> bookingHistory = new ArrayList<>();

    public Theatre(int totalSeats) {
        this.totalSeats = totalSeats;
    }

    public synchronized void bookTicket(String userName, int seatsRequested) {
        System.out.println(userName + " trying to book " + seatsRequested + " seats");

        if (seatsRequested <= totalSeats) {
            totalSeats -= seatsRequested;
            bookingHistory.add(new Booking(userName, seatsRequested));
            System.out.println("Booking successful for " + userName);
        } else {
            System.out.println("Not enough seats for " + userName);
        }

        System.out.println("Remaining seats: " + totalSeats);
    }

    public void showBookingHistory() {
        System.out.println("\nBooking History:");
        for (Booking b : bookingHistory) {
            System.out.println(b.getUserName() + " booked " + b.getSeatsBooked() + " seats");
        }
    }
}
