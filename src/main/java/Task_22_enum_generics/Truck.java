package Task_22_enum_generics;

public class Truck extends Vehicle{
    public Truck(String brand, int maxSpeed) {
        super(brand, maxSpeed);
    }

    @Override
    public VehicleType getVehicleType() {
        return VehicleType.TRUCK;
    }

    @Override
    public void showInfo() {
        System.out.println(brand + " (Грузовик, макс. скорость: " + maxSpeed + " км/ч)");
    }
}
