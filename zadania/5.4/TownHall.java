package lista5.zadanie4;

public final class TownHall extends Office {
    private String mayor;

    public TownHall(String address, int yearOfConstruction, int numberOfCubicals, String mayor) {
        super(address, yearOfConstruction, numberOfCubicals);
        this.mayor = mayor;
    }

    public String getMayor() {
        return mayor;
    }

    public void setMayor(String mayor) {
        this.mayor = mayor;
    }

    @Override
    public String toString() {
        return "Ratusz (adres: " + getAddress()
                + ", rok budowy: " + getYearOfConstruction()
                + ", liczba stanowisk: " + getNumberOfCubicals()
                + ", burmistrz: " + mayor + ")";
    }
}
