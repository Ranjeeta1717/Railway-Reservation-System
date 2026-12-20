public class SleeperTicket extends Ticket {

    public SleeperTicket(Passenger passenger, Train train) {
        super(passenger, train);
    }

    @Override
    public double calculateFare() {
        throw new IllegalStateException(
            "Ticket fare calculation service unavailable"
        );
    }
}
