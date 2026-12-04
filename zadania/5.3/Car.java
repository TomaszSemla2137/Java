package lista5.zadanie3;

import java.util.Objects;

import lista5.zadanie2.DrivingDifficulty;
import lista5.zadanie2.Vehicle;

public class Car extends Vehicle {
    public Car(String name, int numberOfWheels, DrivingDifficulty drivingDifficulty) {
        super(name, numberOfWheels, drivingDifficulty);
    }

    @Override
    public String toString() {
        return "Samochód: " + getName() + ", kół: " + getNumberOfWheels()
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
        Car car = (Car) object;
        return Objects.equals(getName(), car.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName());
    }
}
