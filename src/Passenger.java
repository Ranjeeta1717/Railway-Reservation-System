public class Passenger {
    private String name;
    private int age;

    public Passenger(String name, int age) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Passenger name cannot be empty.");
        }
        if (age < 1 || age > 120) {
            throw new IllegalArgumentException("Passenger age must be between 1 and 120.");
        }
        this.name = name.trim();
        this.age = age;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
}