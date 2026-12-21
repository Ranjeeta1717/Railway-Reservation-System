public class SleeperTicket extends Ticket {

    public SleeperTicket(Passenger passenger, Train train) {
        super(passenger, train);
    }

    @Override
    public double calculateFare() {
        return getTrain().getBaseFare() * 1.25;
    }
}
