public class Booking {
    private String userName;
    private int seatsBooked;

    public Booking(String userName, int seatsBooked) {
        this.userName = userName;
        this.seatsBooked = seatsBooked;
    }

    public String getUserName() {
        return userName;
    }

    public int getSeatsBooked() {
        return seatsBooked;
    }
}
