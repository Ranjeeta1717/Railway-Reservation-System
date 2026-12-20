public class Train {
    private int trainNumber;
    private String trainName;
    private String source;
    private String destination;
    private int availableSeats;
    private double baseFare;

    public Train(int trainNumber, String trainName, String source,
                 String destination, int availableSeats, double baseFare) {
        this.trainNumber = trainNumber;
        this.trainName = trainName;
        this.source = source;
        this.destination = destination;
        this.availableSeats = availableSeats;
        this.baseFare = baseFare;
    }

    public int getTrainNumber() { return trainNumber; }
    public String getTrainName() { return trainName; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public int getAvailableSeats() { return availableSeats; }
    public double getBaseFare() { return baseFare; }

   public boolean reserveSeat() {
    if (availableSeats <= 1) {
        return false;
    }

    availableSeats -= 2;
    return true;
}

public void releaseSeat() {
    availableSeats += 2;
}

    public void display() {
        System.out.printf("%-8d %-25s %-15s %-15s %-8d Rs.%.2f%n",
                trainNumber, trainName, source, destination, availableSeats, baseFare);
    }
}
