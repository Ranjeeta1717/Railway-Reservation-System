import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ReservationManager manager = new ReservationManager();

        // Sample train data
        manager.addTrain(new Train(12627, "Karnataka Express", "Bengaluru", "New Delhi", 20, 650.0));
        manager.addTrain(new Train(16589, "Rani Chennamma Express", "Bengaluru", "Miraj", 15, 420.0));
        manager.addTrain(new Train(12007, "Shatabdi Express", "Bengaluru", "Chennai", 25, 550.0));
        manager.addTrain(new Train(12785, "Kacheguda Express", "Bengaluru", "Hyderabad", 18, 480.0));
        manager.addTrain(new Train(16526, "Island Express", "Bengaluru", "Kanyakumari", 22, 600.0));

        int choice;
        do {
            System.out.println("\n===== RAILWAY RESERVATION SYSTEM =====");
            System.out.println("1. View trains");
            System.out.println("2. Book ticket");
            System.out.println("3. Cancel ticket");
            System.out.println("4. View booking by PNR");
            System.out.println("5. View all bookings");
            System.out.println("6. Search trains by route");
            System.out.println("7. View fare chart for a train");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");
            choice = readInt(sc);

            switch (choice) {
                case 1:
                    manager.displayTrains();
                    break;
                case 2:
                    System.out.print("Passenger name: ");
                    String name = sc.nextLine().trim();
                    System.out.print("Age: ");
                    int age = readInt(sc);
                    System.out.print("Train number: ");
                    int trainNo = readInt(sc);
                    if (manager.hasTrain(trainNo)) {
                        manager.displayFareChart(trainNo);
                    } else {
                        System.out.println("Ticket category: 1. General  2. Sleeper  3. AC");
                    }
                    int category = readCategory(sc);
                    String type = category == 2 ? "Sleeper" : category == 3 ? "AC" : "General";
                    manager.bookTicket(new Passenger(name, age), trainNo, type);
                    break;
                case 3:
                    System.out.print("Enter PNR to cancel: ");
                    manager.cancelTicket(sc.nextLine().trim());
                    break;
                case 4:
                    System.out.print("Enter PNR: ");
                    manager.viewBooking(sc.nextLine().trim());
                    break;
                case 5:
                    manager.viewAllBookings();
                    break;
                case 6:
                    System.out.print("Enter source city (or press Enter for any): ");
                    String source = sc.nextLine().trim();
                    System.out.print("Enter destination city (or press Enter for any): ");
                    String destination = sc.nextLine().trim();
                    manager.searchTrains(source, destination);
                    break;
                case 7:
                    System.out.print("Enter train number for fare chart: ");
                    manager.displayFareChart(readInt(sc));
                    break;
                case 8:
                    System.out.println("Thank you for using Railway Reservation System!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 8);
        sc.close();
    }

    private static int readCategory(Scanner sc) {
        while (true) {
            System.out.print("Choose category (1-3): ");
            int category = readInt(sc);
            if (category >= 1 && category <= 3) {
                return category;
            }
            System.out.println("Invalid category. Please enter 1, 2, or 3.");
        }
    }

    private static int readInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            sc.nextLine();
        }
        int value = sc.nextInt();
        sc.nextLine();
        return value;
    }
}