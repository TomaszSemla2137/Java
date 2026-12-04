package lista5.zadanie2;

public class Main {
    public static void main(String[] args) {
        // Anonimowa podklasa pozwala utworzyć obiekt klasy abstrakcyjnej.
        Vehicle vehicle = new Vehicle("Rower", 2, DrivingDifficulty.EASY) {
        };

        System.out.println(vehicle.getName() + " kosztuje " + vehicle.getPrice() + " zł.");
        vehicle.setDrivingDifficulty(DrivingDifficulty.MEDIUM);
        System.out.println("Poziom trudności: " + vehicle.getDrivingDifficulty());
    }
}
