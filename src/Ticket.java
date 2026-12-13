public abstract class Ticket {
    private Passenger passenger;
    private Train train;

    public Ticket(Passenger passenger, Train train) {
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
        System.out.println("\n----- TICKET DETAILS -----");
        System.out.println("PNR          : " + pnr);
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