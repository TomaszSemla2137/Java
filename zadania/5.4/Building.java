package lista5.zadanie4;

public class Building {
    private String address;
    private int yearOfConstruction;

    public Building(String address, int yearOfConstruction) {
        this.address = address;
        this.yearOfConstruction = yearOfConstruction;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getYearOfConstruction() {
        return yearOfConstruction;
    }

    public void setYearOfConstruction(int yearOfConstruction) {
        this.yearOfConstruction = yearOfConstruction;
    }

    @Override
    public String toString() {
        return "adres: " + address + ", rok budowy: " + yearOfConstruction;
    }
}
