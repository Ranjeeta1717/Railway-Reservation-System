public interface ReservationOperations {
    void bookTicket(Passenger passenger, int trainNumber, String category);
    void cancelTicket(String pnr);
    void viewBooking(String pnr);
    void viewAllBookings();
    void searchTrains(String source, String destination);
}