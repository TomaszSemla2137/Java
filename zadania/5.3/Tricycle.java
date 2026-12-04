package lista5.zadanie3;

import java.util.Objects;

import lista5.zadanie2.DrivingDifficulty;
import lista5.zadanie2.Vehicle;

public class Tricycle extends Vehicle {
    public Tricycle(String name, int numberOfWheels, DrivingDifficulty drivingDifficulty) {
        super(name, numberOfWheels, drivingDifficulty);
    }

    @Override
    public String toString() {
        return "Trójkołowiec: " + getName() + ", kół: " + getNumberOfWheels()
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
        Tricycle tricycle = (Tricycle) object;
        return Objects.equals(getName(), tricycle.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName());
    }
}
