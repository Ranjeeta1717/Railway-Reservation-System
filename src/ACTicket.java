public class ACTicket extends Ticket {
    public ACTicket(Passenger passenger, Train train) { super(passenger, train); }
    @Override
    public double calculateFare() { return getTrain().getBaseFare() * 1.80; }
}