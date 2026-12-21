public class Train {
    private int trainNumber;
    private String trainName;
    private String source;
    private String destination;
    private int availableSeats;
    private int totalSeats;
    private double baseFare;

    public Train(int trainNumber, String trainName, String source,
                 String destination, int availableSeats, double baseFare) {
        if (trainNumber <= 0) {
            throw new IllegalArgumentException("Train number must be positive.");
        }
        if (trainName == null || trainName.trim().isEmpty()) {
            throw new IllegalArgumentException("Train name cannot be empty.");
        }
        if (source == null || source.trim().isEmpty()) {
            throw new IllegalArgumentException("Source station cannot be empty.");
        }
        if (destination == null || destination.trim().isEmpty()) {
            throw new IllegalArgumentException("Destination station cannot be empty.");
        }
        if (availableSeats < 0) {
            throw new IllegalArgumentException("Available seats cannot be negative.");
        }
        if (baseFare < 0 || Double.isNaN(baseFare) || Double.isInfinite(baseFare)) {
            throw new IllegalArgumentException("Base fare must be a valid non-negative number.");
        }
        this.trainNumber = trainNumber;
        this.trainName = trainName.trim();
        this.source = source.trim();
        this.destination = destination.trim();
        this.availableSeats = availableSeats;
        this.totalSeats = availableSeats;
        this.baseFare = baseFare;
    }

    public int getTrainNumber() { return trainNumber; }
    public String getTrainName() { return trainName; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public int getAvailableSeats() { return availableSeats; }
    public int getTotalSeats() { return totalSeats; }
    public double getBaseFare() { return baseFare; }

    public boolean reserveSeat() {
        if (availableSeats <= 0) {
            return false;
        }
        availableSeats--;
        return true;
    }

    public void releaseSeat() {
        if (availableSeats < totalSeats) {
            availableSeats++;
        }
    }

    public void display() {
        System.out.printf("%-8d %-25s %-15s %-15s %-8d Rs.%.2f%n",
                trainNumber, trainName, source, destination, availableSeats, baseFare);
    }
}
