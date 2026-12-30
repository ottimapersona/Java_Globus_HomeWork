package Task_18_calc;

public class Calc {
    // Метод для сложения ДВУХ чисел
    public static int sum(int a, int b) {
        return a + b;
    }

    // Метод для сложения ТРЁХ чисел
    public static int sum(int a, int b, int c) {
        return a + b + c;
    }

    // Метод main для проверки работы
    public static void main(String[] args) {

        // Вызываем перегруженные методы
        int result1 = sum(5, 10);
        System.out.println("Сумма двух чисел: 5 + 10 = " + result1);

        int result2 = sum(5, 10, 15);
        System.out.println("Сумма трёх чисел: 5 + 10 + 15 = " + result2);

    }
}
