package Task_20;

class Vehicle {
    protected String brand;
    protected int maxSpeed;

    private int currentSpeed;

    public Vehicle(String brand, int maxSpeed) {
        this.brand = brand;
        this.maxSpeed = maxSpeed;
        this.currentSpeed = 0; // Изначально транспорт стоит
    }

    public int getCurrentSpeed() {
        return currentSpeed;
    }

    public void accelerate(int speed) {
        if (speed < 0) {
            System.out.println("Скорость не может быть отрицательной!");
            return;
        }
        if (speed > maxSpeed) {
            currentSpeed = maxSpeed; // Ограничиваем максимумом
            System.out.println("Предельно допустимая скорость: " + maxSpeed + " км/ч");
        } else {
            currentSpeed = speed;
        }
    }

    public void showInfo() {
        System.out.println(brand + ": макс. скорость " + maxSpeed + " км/ч");
    }
}

class Car extends Vehicle {
    public Car(String brand, int maxSpeed) {
        super(brand, maxSpeed); // Передаём данные родителю
    }

    @Override
    public void showInfo() {
        System.out.println(brand + " (легковая)");
    }
}

class Truck extends Vehicle {
    public Truck(String brand, int maxSpeed) {
        super(brand, maxSpeed);
    }

    @Override
    public void showInfo() {
        System.out.println(brand + " (грузовик)");
    }
}
