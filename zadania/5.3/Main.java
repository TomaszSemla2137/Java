package lista5.zadanie3;

import lista5.zadanie2.DrivingDifficulty;

public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 4, DrivingDifficulty.MEDIUM);
        Motorcycle motorcycle = new Motorcycle("Honda", 2, DrivingDifficulty.HARD);
        Tricycle tricycle = new Tricycle("Rower trójkołowy", 3, DrivingDifficulty.EASY);
        Car anotherCar = new Car("Toyota", 6, DrivingDifficulty.HARD);

        System.out.println(car);
        System.out.println(motorcycle);
        System.out.println(tricycle);
        System.out.println("Samochody mają tę samą nazwę: " + car.equals(anotherCar));
    }
}
