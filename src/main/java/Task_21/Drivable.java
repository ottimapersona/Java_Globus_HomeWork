package Task_21;

// 1. ИНТЕРФЕЙС (без public, так как всё в одном файле)
interface Drivable {
    void accelerate(int speedChange);
    void brake();
    void showInfo();
    int getCurrentSpeed();
}
// 2. АБСТРАКТНЫЙ КЛАСС
abstract class Vehicle implements Drivable {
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

    @Override
    public void showInfo() {
        System.out.println(brand + " (Макс. скорость: " + maxSpeed + " км/ч, Тип: " + getVehicleType() + ")");
    }

    // Абстрактный метод для наследников
    public abstract String getVehicleType();
}

// 3. КОНКРЕТНЫЕ КЛАССЫ
class Car extends Vehicle {
    public Car(String brand, int maxSpeed) {
        super(brand, maxSpeed);
    }

    @Override
    public String getVehicleType() {
        return "Легковой автомобиль";
    }
}

class Truck extends Vehicle {
    public Truck(String brand, int maxSpeed) {
        super(brand, maxSpeed);
    }

    @Override
    public String getVehicleType() {
        return "Грузовик";
    }

    @Override
    public void showInfo() {
        System.out.println(brand + " (Грузовик, макс. скорость: " + maxSpeed + " км/ч)");
    }
}

