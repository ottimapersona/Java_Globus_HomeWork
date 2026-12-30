package Task_22_enum_generics;

import java.util.ArrayList;
import java.util.List;

public class Garage<T extends Vehicle> {
    private List<T> vehicles = new ArrayList<>();

    public void addVehicle(T vehicle) {
        vehicles.add(vehicle);
        System.out.println("Добавлен в гараж: " + vehicle.brand);
    }

    public void showAllInfo() {
        for (T v : vehicles) {
            v.showInfo();
        }
    }

    public T getFastestVehicle() {
        if (vehicles.isEmpty()) return null;

        T fastest = vehicles.get(0);
        for (T v : vehicles) {
            if (v.maxSpeed > fastest.maxSpeed) {
                fastest = v;
            }
        }
        return fastest;
    }
}
