public class GeneralTicket extends Ticket {
    public GeneralTicket(Passenger passenger, Train train) { super(passenger, train); }
    @Override
    public double calculateFare() { return getTrain().getBaseFare(); }
}