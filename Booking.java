public class Booking {

    private final int bookingId;
    private final Passenger passenger;
    private final Travel travel;
    private String status;

    public Booking(int bookingId, Passenger passenger, Travel travel) {

        this.bookingId = bookingId;
        this.passenger = passenger;
        this.travel = travel;
        this.status = "CONFIRMED";
    }

    public int getBookingId() {
        return bookingId;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public Travel getTravel() {
        return travel;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void display() {

        System.out.println("Booking ID: " + bookingId);

        passenger.display();
        travel.display();

        System.out.println("Booking Status: " + status);
    }
}