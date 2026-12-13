import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;

public class ReservationManager implements ReservationOperations {
    private Map<Integer, Train> trains = new LinkedHashMap<>();
    private Map<String, Ticket> bookings = new LinkedHashMap<>();
    private Random random = new Random();

    public void addTrain(Train train) {
        trains.put(train.getTrainNumber(), train);
    }

    public void displayTrains() {
        System.out.println("\nTRAIN LIST");
        System.out.printf("%-8s %-25s %-15s %-15s %-8s %s%n",
                "Number", "Name", "Source", "Destination", "Seats", "Base Fare");
        for (Train train : trains.values()) train.display();
    }

    @Override
    public void bookTicket(Passenger passenger, int trainNumber, String category) {
        if (passenger.getName().isEmpty() || passenger.getAge() <= 0) {
            System.out.println("Invalid passenger details.");
            return;
        }
        Train train = trains.get(trainNumber);
        if (train == null) {
            System.out.println("Train not found.");
            return;
        }
        if (!train.reserveSeat()) {
            System.out.println("Sorry, no seats are available.");
            return;
        }

        Ticket ticket;
        switch (category.toLowerCase()) {
            case "sleeper": ticket = new SleeperTicket(passenger, train); break;
            case "ac": ticket = new ACTicket(passenger, train); break;
            default: ticket = new GeneralTicket(passenger, train);
        }

        String pnr;
        do {
            pnr = String.valueOf(100000 + random.nextInt(900000));
        } while (bookings.containsKey(pnr));

        bookings.put(pnr, ticket);
        System.out.println("Ticket booked successfully!");
        ticket.displayDetails(pnr);
    }

    @Override
    public void cancelTicket(String pnr) {
        Ticket ticket = bookings.remove(pnr);
        if (ticket == null) {
            System.out.println("Booking not found. Check the PNR.");
            return;
        }
        ticket.train.releaseSeat();
        System.out.println("Ticket with PNR " + pnr + " cancelled successfully.");
    }

    @Override
    public void viewBooking(String pnr) {
        Ticket ticket = bookings.get(pnr);
        if (ticket == null) {
            System.out.println("Booking not found. Check the PNR.");
            return;
        }
        ticket.displayDetails(pnr);
    }
}