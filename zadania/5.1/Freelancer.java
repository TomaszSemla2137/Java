package lista5.zadanie1;

public class Freelancer extends Employee {
    private double hourlyRate;
    private int workHours;

    public Freelancer(String firstName, String lastName, double hourlyRate, int workHours) {
        // super(...) inicjalizuje pola klasy bazowej.
        super(firstName, lastName, 0.0);
        this.hourlyRate = hourlyRate;
        this.workHours = workHours;
    }

    @Override
    public double calculateSalary() {
        return this.hourlyRate * this.workHours;
    }

    @Override
    public String toString() {
        return "[Freelancer] " + super.toString();
    }
}