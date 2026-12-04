package lista5.zadanie4;

public class House extends Building {
    private int numberOfRooms;

    public House(String address, int yearOfConstruction, int numberOfRooms) {
        super(address, yearOfConstruction);
        this.numberOfRooms = numberOfRooms;
    }

    public int getNumberOfRooms() {
        return numberOfRooms;
    }

    public void setNumberOfRooms(int numberOfRooms) {
        this.numberOfRooms = numberOfRooms;
    }

    @Override
    public String toString() {
        return "Dom (" + super.toString() + "), liczba pokoi: " + numberOfRooms;
    }
}
