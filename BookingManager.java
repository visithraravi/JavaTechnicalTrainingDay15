import java.util.ArrayList;
import java.util.Scanner;

public class BookingManager {

    private final ArrayList<Passenger> passengers = new ArrayList<>();
    private final ArrayList<Travel> travels = new ArrayList<>();
    private final ArrayList<Booking> bookings = new ArrayList<>();

    private final Scanner sc;

    private int passengerId = 101;
    private int travelId = 201;
    private int bookingId = 301;

    private Passenger currentPassenger;

    public BookingManager(Scanner sc) {
        this.sc = sc;
    }

    // REGISTER PASSENGER

public void registerPassenger() {

    System.out.print("Enter Name: ");
    String name = sc.nextLine();

    String phone;

    while (true) {
        System.out.print("Enter 10 Digit Phone Number: ");
        phone = sc.nextLine();

        if (phone.matches("^[0-9]{10}$")) {
            break;
        } else {
            System.out.println("Invalid Phone Number! Enter exactly 10 digits.");
        }
    }

    Passenger p = new Passenger(passengerId, name, phone);

    passengers.add(p);
    currentPassenger = p;

    System.out.println("Registration Successful!");
    System.out.println("Your Passenger ID: " + passengerId);

    passengerId++;
}


    // VIEW PASSENGERS
    public void viewPassengers() {

        if (passengers.isEmpty()) {
            System.out.println("No Passengers Found");
            return;
        }

        for (Passenger p : passengers) {
            p.display();
            System.out.println();
        }
    }

    // UPDATE PASSENGER DETAILS
    public void updatePassenger() {

        if (currentPassenger == null) {
            System.out.println("Please Register First!");
            return;
        }

        System.out.print("Enter New Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Phone: ");
        String phone = sc.nextLine();

        currentPassenger.setName(name);
        currentPassenger.setPhone(phone);

        System.out.println("Passenger Details Updated!");
    }

    // ADD TRAVEL
    public void addTravel() {

        System.out.print("Enter Source: ");
        String source = sc.nextLine();

        System.out.print("Enter Destination: ");
        String destination = sc.nextLine();

        System.out.print("Enter Date: ");
        String date = sc.nextLine();

        System.out.print("Enter Fare: ");
        double fare = sc.nextDouble();
        sc.nextLine();

        if (fare <= 0) {
            System.out.println("Enter a Valid Fare!");
            return;
        }

        Travel t = new Travel(travelId, source, destination, date, fare);

        travels.add(t);

        System.out.println("Travel Added Successfully!");
        System.out.println("Travel ID: " + travelId);

        travelId++;
    }

    // VIEW TRAVELS
    public void viewTravels() {

        if (travels.isEmpty()) {
            System.out.println("No Travels Available");
            return;
        }

        for (Travel t : travels) {
            t.display();
            System.out.println();
        }
    }

    // UPDATE TRAVEL
    public void updateTravel() {

        if (travels.isEmpty()) {
            System.out.println("No Travels Available");
            return;
        }

        viewTravels();

        System.out.print("Enter Travel ID to Update: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Travel t : travels) {

            if (t.getId() == id) {

                System.out.print("Enter New Source: ");
                String source = sc.nextLine();

                System.out.print("Enter New Destination: ");
                String destination = sc.nextLine();

                System.out.print("Enter New Date: ");
                String date = sc.nextLine();

                System.out.print("Enter New Fare: ");
                double fare = sc.nextDouble();
                sc.nextLine();

                if (fare <= 0) {
                    System.out.println("Invalid Fare!");
                    return;
                }

                t.setSource(source);
                t.setDestination(destination);
                t.setDate(date);
                t.setFare(fare);

                System.out.println("Travel Updated Successfully!");
                return;
            }
        }

        System.out.println("Travel Not Found");
    }

    // DELETE TRAVEL
    public void deleteTravel() {

        if (travels.isEmpty()) {
            System.out.println("No Travels Available");
            return;
        }

        viewTravels();

        System.out.print("Enter Travel ID to Delete: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < travels.size(); i++) {

            if (travels.get(i).getId() == id) {

                boolean booked = false;

                for (Booking b : bookings) {

                    if (b.getTravel().getId() == id
                            && b.getStatus().equals("CONFIRMED")) {
                        booked = true;
                        break;
                    }
                }

                if (booked) {
                    System.out.println("This Travel Has Active Bookings!");
                    return;
                }

                travels.remove(i);

                System.out.println("Travel Deleted Successfully!");
                return;
            }
        }

        System.out.println("Travel Not Found");
    }

    // CREATE BOOKING
    public void createBooking() {

        if (currentPassenger == null) {
            System.out.println("Please Register First!");
            return;
        }

        if (travels.isEmpty()) {
            System.out.println("No Travels Available");
            return;
        }

        viewTravels();

        System.out.print("Enter Travel ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Travel t : travels) {

            if (t.getId() == id) {

                Booking b = new Booking(
                        bookingId, currentPassenger, t);

                bookings.add(b);

                System.out.println("Booking Successful!");
                System.out.println("Booking ID: " + bookingId);
                System.out.println("Passenger: " + currentPassenger.getId());

                // AUTOMATIC FARE
                System.out.println("Payment Amount: Rs." + t.getFare());

                bookingId++;
                return;
            }
        }

        System.out.println("Invalid Travel ID");
    }

    // VIEW ALL BOOKINGS - ADMIN
    public void viewAllBookings() {

        if (bookings.isEmpty()) {
            System.out.println("No Bookings Found");
            return;
        }

        for (Booking b : bookings) {
            b.display();
            System.out.println();
        }
    }

    // VIEW MY BOOKINGS - USER
    public void viewMyBookings() {

        if (currentPassenger == null) {
            System.out.println("Please Register First!");
            return;
        }

        boolean found = false;

        for (Booking b : bookings) {

            if (b.getPassenger().getId() == currentPassenger.getId()) {

                b.display();
                System.out.println();

                found = true;
            }
        }

        if (!found) {
            System.out.println("You Have No Bookings");
        }
    }

    // CANCEL BOOKING
    public void cancelBooking() {

        if (currentPassenger == null) {
            System.out.println("Please Register First!");
            return;
        }

        boolean found = false;

        for (Booking b : bookings) {

            if (b.getPassenger().getId() == currentPassenger.getId()
                    && b.getStatus().equals("CONFIRMED")) {

                b.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Active Bookings Found");
            return;
        }

        System.out.print("Enter Booking ID to Cancel: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Booking b : bookings) {

            if (b.getBookingId() == id
                    && b.getPassenger().getId() == currentPassenger.getId()
                    && b.getStatus().equals("CONFIRMED")) {

                b.setStatus("CANCELLED");

                System.out.println("Booking Cancelled Successfully!");
                return;
            }
        }

        System.out.println("Booking Not Found");
    }
}