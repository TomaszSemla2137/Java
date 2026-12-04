package lista5.zadanie1;

public abstract class Employee {
    protected String firstName;
    protected String lastName;
    protected double salary;

    public Employee(String firstName, String lastName, double salary) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.salary = salary;
    }

    public abstract double calculateSalary();

    @Override
    public String toString() {
        return firstName + " " + lastName + " | Wypłata: " + calculateSalary();
    }
}