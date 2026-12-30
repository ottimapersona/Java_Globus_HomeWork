package Task_22_enum_generics;

public class Car extends Vehicle {
    public Car(String brand, int maxSpeed) {
        super(brand, maxSpeed);
    }

    @Override
    public VehicleType getVehicleType() {
        return VehicleType.CAR;
    }

}
