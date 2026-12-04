package lista5.zadanie2;

public abstract class Vehicle {
    private String name;
    private int numberOfWheels;
    private DrivingDifficulty drivingDifficulty;

    public Vehicle(String name, int numberOfWheels, DrivingDifficulty drivingDifficulty) {
        this.name = name;
        this.numberOfWheels = numberOfWheels;
        this.drivingDifficulty = drivingDifficulty;
    }

    public double getPrice() {
        return numberOfWheels * 1000.0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getNumberOfWheels() {
        return numberOfWheels;
    }

    public void setNumberOfWheels(int numberOfWheels) {
        this.numberOfWheels = numberOfWheels;
    }

    public DrivingDifficulty getDrivingDifficulty() {
        return drivingDifficulty;
    }

    public void setDrivingDifficulty(DrivingDifficulty drivingDifficulty) {
        this.drivingDifficulty = drivingDifficulty;
    }
}
