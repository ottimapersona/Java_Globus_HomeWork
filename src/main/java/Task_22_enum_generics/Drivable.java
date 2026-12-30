package Task_22_enum_generics;

public interface Drivable {
    void accelerate(int speedChange);
    void brake();
    void showInfo();
    int getCurrentSpeed();
    VehicleType getVehicleType();
}
