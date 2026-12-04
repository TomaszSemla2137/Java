package lista5.zadanie4;

public class Office extends Building {
    private int numberOfCubicals;

    public Office(String address, int yearOfConstruction, int numberOfCubicals) {
        super(address, yearOfConstruction);
        this.numberOfCubicals = numberOfCubicals;
    }

    public int getNumberOfCubicals() {
        return numberOfCubicals;
    }

    public void setNumberOfCubicals(int numberOfCubicals) {
        this.numberOfCubicals = numberOfCubicals;
    }

    @Override
    public String toString() {
        return "Biuro (" + super.toString() + "), liczba stanowisk: " + numberOfCubicals;
    }
}
