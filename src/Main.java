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

        int choice = 0;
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
            Integer input = readInt(sc, "Enter choice: ");
            if (input == null) {
                System.out.println("\nInput stream closed. Exiting Railway Reservation System.");
                break;
            }
            choice = input;

            switch (choice) {
                case 1:
                    manager.displayTrains();
                    break;
                case 2:
                    String name = readName(sc);
                    if (name == null) {
                        break;
                    }
                    Integer age = readAge(sc);
                    if (age == null) {
                        break;
                    }
                    Integer trainNo = readInt(sc, "Train number: ");
                    if (trainNo == null) {
                        break;
                    }
                    if (!manager.hasTrain(trainNo)) {
                        System.out.println("Train not found. Please select a valid train number.");
                        break;
                    }
                    manager.displayFareChart(trainNo);
                    Integer category = readCategory(sc);
                    if (category == null) {
                        break;
                    }
                    String type = category == 2 ? "Sleeper" : category == 3 ? "AC" : "General";
                    manager.bookTicket(new Passenger(name, age), trainNo, type);
                    break;
                case 3:
                    String cancelPnr = readLine(sc, "Enter PNR to cancel: ");
                    if (cancelPnr != null) {
                        manager.cancelTicket(cancelPnr.trim());
                    }
                    break;
                case 4:
                    String viewPnr = readLine(sc, "Enter PNR: ");
                    if (viewPnr != null) {
                        manager.viewBooking(viewPnr.trim());
                    }
                    break;
                case 5:
                    manager.viewAllBookings();
                    break;
                case 6:
                    String source = readLine(sc, "Enter source city (or press Enter for any): ");
                    if (source == null) {
                        break;
                    }
                    String destination = readLine(sc, "Enter destination city (or press Enter for any): ");
                    if (destination == null) {
                        break;
                    }
                    manager.searchTrains(source.trim(), destination.trim());
                    break;
                case 7:
                    Integer fareTrainNo = readInt(sc, "Enter train number for fare chart: ");
                    if (fareTrainNo != null) {
                        manager.displayFareChart(fareTrainNo);
                    }
                    break;
                case 8:
                    System.out.println("Thank you for using Railway Reservation System!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 8.");
            }
        } while (choice != 8);
        sc.close();
    }

    private static String readName(Scanner sc) {
        while (true) {
            String input = readLine(sc, "Passenger name: ");
            if (input == null) {
                return null;
            }
            String name = input.trim();
            if (name.isEmpty()) {
                System.out.println("Passenger name cannot be empty. Please enter a valid name.");
            } else if (!name.matches("^[\\p{L}][\\p{L} .'-]*$")) {
                System.out.println("Invalid name. Please use letters, spaces, dots, hyphens, or apostrophes only.");
            } else {
                return name;
            }
        }
    }

    private static Integer readAge(Scanner sc) {
        while (true) {
            Integer age = readInt(sc, "Age: ");
            if (age == null) {
                return null;
            }
            if (age < 1 || age > 120) {
                System.out.println("Invalid age. Please enter a valid age between 1 and 120.");
            } else {
                return age;
            }
        }
    }

    private static Integer readCategory(Scanner sc) {
        while (true) {
            Integer category = readInt(sc, "Choose category (1-3): ");
            if (category == null) {
                return null;
            }
            if (category >= 1 && category <= 3) {
                return category;
            }
            System.out.println("Invalid category. Please enter 1, 2, or 3.");
        }
    }

    private static String readLine(Scanner sc, String prompt) {
        System.out.print(prompt);
        if (!sc.hasNextLine()) {
            return null;
        }
        return sc.nextLine();
    }

    private static Integer readInt(Scanner sc, String prompt) {
        while (true) {
            String input = readLine(sc, prompt);
            if (input == null) {
                return null;
            }
            String trimmed = input.trim();
            if (trimmed.isEmpty()) {
                System.out.println("Input cannot be empty. Please enter a valid number.");
                continue;
            }
            try {
                return Integer.parseInt(trimmed);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }
}