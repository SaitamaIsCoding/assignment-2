package fleet;

public class Bus extends Vehicle implements Servicable {

    private int passengerCapacity;

    public Bus(String model, int year, double basePrice, int passengerCapacity) {
        super(model, year, basePrice);
        this.passengerCapacity = passengerCapacity;
    }

    @Override
    public double calculateInsuranceFee() {
        int age = getAge(2025);
        return basePrice * 0.08 + passengerCapacity * 20 + age * 150;
    }

    @Override
    public void performService() {
        System.out.println("Bus " + model + " is undergoing full maintenance.");
    }

    @Override
    public int getServiceIntervalKm() {
        return 10000;
    }

    @Override
    public String toString() {
        return "Bus | " + super.toString() +
                ", Capacity: " + passengerCapacity;
    }
}

