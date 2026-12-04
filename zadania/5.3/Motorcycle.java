package lista5.zadanie3;

import java.util.Objects;

import lista5.zadanie2.DrivingDifficulty;
import lista5.zadanie2.Vehicle;

public class Motorcycle extends Vehicle {
    public Motorcycle(String name, int numberOfWheels, DrivingDifficulty drivingDifficulty) {
        super(name, numberOfWheels, drivingDifficulty);
    }

    @Override
    public String toString() {
        return "Motocykl: " + getName() + ", kół: " + getNumberOfWheels()
                + ", trudność: " + getDrivingDifficulty() + ", cena: " + getPrice() + " zł";
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        Motorcycle motorcycle = (Motorcycle) object;
        return Objects.equals(getName(), motorcycle.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName());
    }
}
