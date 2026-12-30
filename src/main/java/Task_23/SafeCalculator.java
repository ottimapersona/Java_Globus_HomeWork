package Task_23;

public class SafeCalculator {
    public static void main(String[] args) {
        System.out.println("=== Запуск тестов калькулятора ===\n");

        // ТЕСТ 1: Всё хорошо (Позитивный тест)
        testCalculation(10, 5, "+");

        // ТЕСТ 2: Деление на ноль (Негативный тест)
        testCalculation(10, 0, "/");

        // ТЕСТ 3: Неверная операция (Негативный тест)
        testCalculation(10, 5, "%");

        // ТЕСТ 4: Переполнение (Граничный тест)
        // Максимальное число для int = 2 147 483 647.
        // Если прибавить к нему 1, произойдет переполнение.
        testCalculation(2_147_483_647, 10, "+");
    }

    /**
     * Этот метод пытается выполнить вычисление и ловит все возможные ошибки.
     */
    public static void testCalculation(int a, int b, String operation) {
        System.out.println("Вычисляем: " + a + " " + operation + " " + b);

        try {
            // Блок try: здесь мы делаем что-то "опасное"
            int result = calculate(a, b, operation);

            // Если ошибки не было, мы дойдем до этой строки
            System.out.println("Успех! Результат: " + result);

        } catch (ArithmeticException e) {
            // Ловим деление на ноль И переполнение
            System.out.println("Математическая ошибка: " + e.getMessage());

        } catch (IllegalArgumentException e) {
            // Ловим неверную операцию (например, "%" вместо "+")
            System.out.println("Ошибка ввода: " + e.getMessage());

        } catch (Exception e) {
            // "Страховочная сетка" на случай любых других непредвиденных ошибок
            System.out.println("Неизвестная ошибка: " + e.getMessage());
        }

        System.out.println("-----------------------------------");
    }

    /**
     * Сама логика вычислений.
     */
    private static int calculate(int a, int b, String operation) {
        switch (operation) {
            case "+":
                // Math.addExact специально создан, чтобы выбрасывать ошибку при переполнении!
                return Math.addExact(a, b);
            case "-":
                return Math.subtractExact(a, b);
            case "*":
                return Math.multiplyExact(a, b);
            case "/":
                if (b == 0) {
                    // Мы САМИ создаем и выбрасываем ошибку, если видим ноль
                    throw new ArithmeticException("Деление на ноль запрещено!");
                }
                return a / b;
            default:
                // Мы САМИ создаем ошибку для неизвестных операций
                throw new IllegalArgumentException("Операция '" + operation + "' не поддерживается");
        }
    }
}
