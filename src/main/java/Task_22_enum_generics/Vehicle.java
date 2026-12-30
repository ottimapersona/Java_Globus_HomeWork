package Task_22_enum_generics;

public abstract class Vehicle implements Drivable {
    protected String brand;
    protected int maxSpeed;
    protected int currentSpeed;

    public Vehicle(String brand, int maxSpeed) {
        this.brand = brand;
        this.maxSpeed = maxSpeed;
        this.currentSpeed = 0;
    }

    @Override
    public void accelerate(int speedChange) {
        int newSpeed = this.currentSpeed + speedChange;
        if (newSpeed < 0) {
            this.currentSpeed = 0;
        } else if (newSpeed > this.maxSpeed) {
            this.currentSpeed = this.maxSpeed;
        } else {
            this.currentSpeed = newSpeed;
        }
    }

    @Override
    public void brake() {
        this.currentSpeed = 0;
    }

    @Override
    public int getCurrentSpeed() {
        return this.currentSpeed;
    }

    public abstract VehicleType getVehicleType();

    @Override
    public void showInfo() {
        System.out.println(brand + " (Макс. скорость: " + maxSpeed + " км/ч, Тип: " + getVehicleType().getDisplayName() + ")");
    }
}
