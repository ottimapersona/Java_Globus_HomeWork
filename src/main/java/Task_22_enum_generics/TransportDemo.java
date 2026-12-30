package Task_22_enum_generics;

public class TransportDemo {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 180);
        Truck truck = new Truck("KAMAZ", 90);

        // Создаем гараж для любого типа Vehicle
        Garage<Vehicle> myGarage = new Garage<>();

        myGarage.addVehicle(car);
        myGarage.addVehicle(truck);

        System.out.println("\n--- Информация о транспорте в гараже ---");
        myGarage.showAllInfo();
        System.out.println("----------------------------------------");

        // Тесты логики
        car.accelerate(80);
        System.out.println("Toyota текущая скорость: " + car.getCurrentSpeed());

        car.accelerate(250);
        System.out.println("Toyota текущая скорость (после попытки 250): " + car.getCurrentSpeed());

        car.accelerate(-200);
        System.out.println("Toyota текущая скорость (после попытки -200): " + car.getCurrentSpeed());

        System.out.println("----------------------------------------");

        truck.accelerate(80);
        System.out.println("KAMAZ текущая скорость: " + truck.getCurrentSpeed());

        truck.accelerate(250);
        System.out.println("KAMAZ текущая скорость (после попытки 250): " + truck.getCurrentSpeed());

        System.out.println("----------------------------------------");

        // Демонстрация Generics
        Vehicle fastest = myGarage.getFastestVehicle();
        System.out.println("Самый быстрый транспорт в гараже: " + fastest.brand + " (" + fastest.maxSpeed + " км/ч)");
    }
}
