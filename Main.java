import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            BookingManager manager = new BookingManager(sc);

            int role;

            do {

                System.out.println("\n===== TRIPSYNC =====");
                System.out.println("1. Admin");
                System.out.println("2. User");
                System.out.println("3. Exit");

                System.out.print("Select Role: ");
                role = sc.nextInt();
                sc.nextLine();

                switch (role) {

                    case 1 -> {

                        int choice;

                        do {

                            System.out.println("\n===== ADMIN MENU =====");
                            System.out.println("1. Add Travel");
                            System.out.println("2. View Travels");
                            System.out.println("3. Update Travel");
                            System.out.println("4. Delete Travel");
                            System.out.println("5. View Passengers");
                            System.out.println("6. View All Bookings");
                            System.out.println("7. Exit");

                            System.out.print("Enter Choice: ");
                            choice = sc.nextInt();
                            sc.nextLine();

                            switch (choice) {

                                case 1 -> manager.addTravel();

                                case 2 -> manager.viewTravels();

                                case 3 -> manager.updateTravel();

                                case 4 -> manager.deleteTravel();

                                case 5 -> manager.viewPassengers();

                                case 6 -> manager.viewAllBookings();

                                case 7 -> System.out.println("Admin Logged Out");

                                default -> System.out.println("Invalid Choice");
                            }

                        } while (choice != 7);
                    }

                    case 2 -> {

                        int choice;

                        do {

                            System.out.println("\n===== USER MENU =====");
                            System.out.println("1. Register Passenger");
                            System.out.println("2. View Travels");
                            System.out.println("3. Create Booking");
                            System.out.println("4. View My Bookings");
                            System.out.println("5. Update My Details");
                            System.out.println("6. Cancel Booking");
                            System.out.println("7. Exit");

                            System.out.print("Enter Choice: ");
                            choice = sc.nextInt();
                            sc.nextLine();

                            switch (choice) {

                                case 1 -> manager.registerPassenger();

                                case 2 -> manager.viewTravels();

                                case 3 -> manager.createBooking();

                                case 4 -> manager.viewMyBookings();

                                case 5 -> manager.updatePassenger();

                                case 6 -> manager.cancelBooking();

                                case 7 -> System.out.println("User Logged Out");

                                default -> System.out.println("Invalid Choice");
                            }

                        } while (choice != 7);
                    }

                    case 3 -> System.out.println("Thank You for Using TripSync!");

                    default -> System.out.println("Invalid Role");
                }

            } while (role != 3);
        }
    }
}