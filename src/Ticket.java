public abstract class Ticket {
    private Passenger passenger;
    private Train train;

    public Ticket(Passenger passenger, Train train) {
        if (train == null) {
            throw new IllegalArgumentException("Train cannot be null.");
        }
        this.passenger = passenger;
        this.train = train;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public Train getTrain() {
        return train;
    }

    public abstract double calculateFare();

    public String getCategory() {
        return getClass().getSimpleName().replace("Ticket", "");
    }

    public void displayDetails(String pnr) {
        if (pnr == null || pnr.trim().isEmpty()) {
            System.out.println("Invalid PNR.");
            return;
        }
        if (passenger == null) {
            System.out.println("Passenger details are unavailable for this ticket.");
            return;
        }
        System.out.println("\n----- TICKET DETAILS -----");
        System.out.println("PNR          : " + pnr.trim());
        System.out.println("Passenger    : " + passenger.getName());
        System.out.println("Age          : " + passenger.getAge());
        System.out.println("Train        : " + train.getTrainName());
        System.out.println("Train Number : " + train.getTrainNumber());
        System.out.println("Route        : " + train.getSource() + " -> " + train.getDestination());
        System.out.println("Category     : " + getCategory());
        System.out.printf("Fare         : Rs.%.2f%n", calculateFare());
        System.out.println("--------------------------");
    }
}