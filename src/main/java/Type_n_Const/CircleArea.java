package Type_n_Const;

public class CircleArea {
           public static void main(String[] args) {

            // 1. Создаем константу для числа π
            // Ключевое слово final запрещает изменять это значение в дальнейшем
            final double PI = 3.14159265359;
            // Есть встроенная константа: final double PI = Math.PI;

            // 2. Задаем радиус круга (пусть будет 7)
            double radius = 7.0;

            // 3. Считаем площадь круга по формуле: S = π * r²
            double area = PI * radius * radius;
            // Можно также использовать Math.pow(radius, 2).

            // 4. Выводим результат
            System.out.println("Радиус круга: " + radius);
            System.out.println("Площадь круга: " + area);

               }
}

