package Task_21;

public class TransportDemo {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 180);
        Truck truck = new Truck("KAMAZ", 90);

        Vehicle[] garage = {car, truck};

        System.out.println("--- Информация о транспорте ---");
        for (Vehicle v : garage) {
            v.showInfo();
        }
        System.out.println("-------------------------------");

        car.accelerate(80);
        System.out.println("Toyota текущая скорость: " + car.getCurrentSpeed());

        car.accelerate(250);
        System.out.println("Toyota текущая скорость: " + car.getCurrentSpeed());

        car.accelerate(-200);
        System.out.println("Toyota текущая скорость: " + car.getCurrentSpeed());

        System.out.println("-------------------------------");

        truck.accelerate(80);
        System.out.println("KAMAZ текущая скорость: " + truck.getCurrentSpeed());

        truck.accelerate(250);
        System.out.println("KAMAZ текущая скорость: " + truck.getCurrentSpeed());

        truck.accelerate(-150);
        System.out.println("KAMAZ текущая скорость: " + truck.getCurrentSpeed());
    }
}
