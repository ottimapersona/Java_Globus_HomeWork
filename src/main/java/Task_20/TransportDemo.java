package Task_20;

public class TransportDemo {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 180);
        Truck truck = new Truck("KAMAZ", 90);

        Vehicle[] garage = {car, truck};
        for (Vehicle v : garage) {
            v.showInfo();
        }

        car.accelerate(80);
        System.out.println("Toyota текущая скорость: " + car.getCurrentSpeed());

        car.accelerate(250); // Попытка превысить максимум
        System.out.println("Toyota текущая скорость: " + car.getCurrentSpeed()); // Будет 180

        car.accelerate(-10); // Попытка задать отрицательную скорость
        System.out.println("Toyota текущая скорость: " + car.getCurrentSpeed()); // Останется 180

        truck.accelerate(80);
        System.out.println("KAMAZ текущая скорость: " + truck.getCurrentSpeed());

        truck.accelerate(250); // Попытка превысить максимум
        System.out.println("KAMAZ текущая скорость: " + truck.getCurrentSpeed()); // Будет 180

        truck.accelerate(-20); // Попытка задать отрицательную скорость
        System.out.println("KAMAZ текущая скорость: " + truck.getCurrentSpeed());


    }
}