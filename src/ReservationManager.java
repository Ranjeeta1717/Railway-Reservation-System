import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import java.util.Set;

public class ReservationManager implements ReservationOperations {
    private static final int MAX_PNR_COUNT = 900000;

    private Map<Integer, Train> trains = new LinkedHashMap<>();
    private Map<String, Ticket> bookings = new LinkedHashMap<>();
    private Set<String> cancelledPnrs = new HashSet<>();
    private Random random = new Random();

    public static boolean isValidPnr(String pnr) {
        return pnr != null && pnr.trim().matches("\\d{6}");
    }

    public boolean isCancelled(String pnr) {
        if (!isValidPnr(pnr)) {
            return false;
        }
        return cancelledPnrs.contains(pnr.trim());
    }

    public void addTrain(Train train) {
        if (train == null) {
            System.out.println("Cannot add a null train.");
            return;
        }
        trains.put(train.getTrainNumber(), train);
    }

    public void displayTrains() {
        if (trains.isEmpty()) {
            System.out.println("\nNo trains available.");
            return;
        }
        System.out.println("\nTRAIN LIST");
        System.out.printf("%-8s %-25s %-15s %-15s %-8s %s%n",
                "Number", "Name", "Source", "Destination", "Seats", "Base Fare");
        for (Train train : trains.values()) {
            train.display();
        }
    }

    public boolean hasTrain(int trainNumber) {
        return trains.containsKey(trainNumber);
    }

    public void displayFareChart(int trainNumber) {
        Train train = trains.get(trainNumber);
        if (train == null) {
            System.out.println("Train not found.");
            return;
        }
        Ticket[] categories = {
            new GeneralTicket(null, train),
            new SleeperTicket(null, train),
            new ACTicket(null, train)
        };
        System.out.println("\nFARE CHART - " + train.getTrainName() + " (" + train.getTrainNumber() + ")");
        for (int i = 0; i < categories.length; i++) {
            System.out.printf("%d. %-8s : Rs.%.2f%n",
                    i + 1, categories[i].getCategory(), categories[i].calculateFare());
        }
    }

    @Override
    public void bookTicket(Passenger passenger, int trainNumber, String category) {
        if (passenger == null || passenger.getName() == null || passenger.getName().trim().isEmpty()
                || passenger.getAge() <= 0 || passenger.getAge() > 120) {
            System.out.println("Invalid passenger details. Name cannot be empty and age must be between 1 and 120.");
            return;
        }
        if (category == null || category.trim().isEmpty()) {
            System.out.println("Invalid ticket category.");
            return;
        }
        Train train = trains.get(trainNumber);
        if (train == null) {
            System.out.println("Train not found.");
            return;
        }

        Ticket ticket;
        switch (category.trim().toLowerCase()) {
            case "general":
                ticket = new GeneralTicket(passenger, train);
                break;
            case "sleeper":
                ticket = new SleeperTicket(passenger, train);
                break;
            case "ac":
                ticket = new ACTicket(passenger, train);
                break;
            default:
                System.out.println("Invalid ticket category. Choose General, Sleeper, or AC.");
                return;
        }

        if (bookings.size() + cancelledPnrs.size() >= MAX_PNR_COUNT) {
            System.out.println("Unable to generate a unique PNR. All PNRs are exhausted.");
            return;
        }

        if (!train.reserveSeat()) {
            System.out.println("Sorry, no seats are available.");
            return;
        }

        String pnr;
        do {
            pnr = String.format("%06d", 100000 + random.nextInt(MAX_PNR_COUNT));
        } while (bookings.containsKey(pnr) || cancelledPnrs.contains(pnr));

        bookings.put(pnr, ticket);
        System.out.println("Ticket booked successfully!");
        ticket.displayDetails(pnr);
    }

    @Override
    public void cancelTicket(String pnr) {
        if (!isValidPnr(pnr)) {
            System.out.println("Invalid PNR. Please enter a valid 6-digit PNR.");
            return;
        }
        String normalizedPnr = pnr.trim();
        Ticket ticket = bookings.remove(normalizedPnr);
        if (ticket == null) {
            if (cancelledPnrs.contains(normalizedPnr)) {
                System.out.println("Ticket with PNR " + normalizedPnr + " has already been cancelled.");
            } else {
                System.out.println("Booking not found. Check the PNR.");
            }
            return;
        }
        cancelledPnrs.add(normalizedPnr);
        ticket.getTrain().releaseSeat();
        System.out.println("Ticket with PNR " + normalizedPnr + " cancelled successfully.");
    }

    @Override
    public void viewBooking(String pnr) {
        if (!isValidPnr(pnr)) {
            System.out.println("Invalid PNR. Please enter a valid 6-digit PNR.");
            return;
        }
        String normalizedPnr = pnr.trim();
        Ticket ticket = bookings.get(normalizedPnr);
        if (ticket == null) {
            if (cancelledPnrs.contains(normalizedPnr)) {
                System.out.println("Ticket with PNR " + normalizedPnr + " has been cancelled.");
            } else {
                System.out.println("Booking not found. Check the PNR.");
            }
            return;
        }
        ticket.displayDetails(normalizedPnr);
    }

    @Override
    public void viewAllBookings() {
        if (bookings.isEmpty()) {
            System.out.println("\nNo active bookings found.");
            return;
        }
        System.out.println("\nALL ACTIVE BOOKINGS (" + bookings.size() + ")");
        System.out.printf("%-8s %-18s %-8s %-24s %-10s %s%n",
                "PNR", "Passenger", "Train#", "Train Name", "Category", "Fare");
        for (Map.Entry<String, Ticket> entry : bookings.entrySet()) {
            Ticket t = entry.getValue();
            System.out.printf("%-8s %-18s %-8d %-24s %-10s Rs.%.2f%n",
                    entry.getKey(),
                    t.getPassenger().getName(),
                    t.getTrain().getTrainNumber(),
                    t.getTrain().getTrainName(),
                    t.getCategory(),
                    t.calculateFare());
        }
    }

    @Override
    public void searchTrains(String source, String destination) {
        String srcQuery = source == null ? "" : source.trim().toLowerCase();
        String destQuery = destination == null ? "" : destination.trim().toLowerCase();
        boolean found = false;

        System.out.println("\nMATCHING TRAINS");
        for (Train train : trains.values()) {
            boolean matchesSrc = srcQuery.isEmpty() || train.getSource().toLowerCase().contains(srcQuery);
            boolean matchesDest = destQuery.isEmpty() || train.getDestination().toLowerCase().contains(destQuery);
            if (matchesSrc && matchesDest) {
                if (!found) {
                    System.out.printf("%-8s %-25s %-15s %-15s %-8s %s%n",
                            "Number", "Name", "Source", "Destination", "Seats", "Base Fare");
                }
                train.display();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No trains found matching that route.");
        }
    }
}
