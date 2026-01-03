package fleet;

public class Car extends Vehicle implements Servicable {

    private int numberOfDoors;

    public Car(String model, int year, double basePrice, int numberOfDoors) {
        super(model, year, basePrice);
        this.numberOfDoors = numberOfDoors;
    }

    @Override
    public double calculateInsuranceFee() {
        int age = getAge(2025);
        return basePrice * 0.05 + age * 100;
    }

    @Override
    public void performService() {
        System.out.println("Car " + model + " is being serviced.");
    }

    @Override
    public int getServiceIntervalKm() {
        return 15000;
    }

    @Override
    public String toString() {
        return "Car | " + super.toString() +
                ", Doors: " + numberOfDoors;
    }
}
