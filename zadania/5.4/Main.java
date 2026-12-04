package lista5.zadanie4;

public class Main {
    public static void main(String[] args) {
        House house = new House("Lipowa 1", 1998, 5);
        Office office = new Office("Kwiatowa 10", 2010, 24);
        TownHall townHall = new TownHall("Rynek 1", 2020, 40, "Jan Kowalski");

        System.out.println(house);
        System.out.println(office);
        System.out.println(townHall);

        // final blokuje dziedziczenie: class Annex extends TownHall { }
    }
}
