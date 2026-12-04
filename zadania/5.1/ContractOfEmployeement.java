package lista5.zadanie1;

public class ContractOfEmployeement extends Employee {
    private double bonus;

    public ContractOfEmployeement(String firstName, String lastName, double salary, double bonus) {
        // super(...) inicjalizuje pola klasy bazowej.
        super(firstName, lastName, salary);
        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return this.salary + this.bonus;
    }

    @Override
    public String toString() {
        return "[Umowa o pracę] " + super.toString();
    }
}