package Type_n_Const;

public class CostCalculator {
    public static void main(String[] args) {

        // 1. Объявляем константы (настройки бизнеса)
        final double PRICE_PER_KG = 250.50;         // Цена за 1 кг
        final double DISCOUNT = 0.10;               // Скидка 10% (в долях единицы)
        final int MIN_KG_FOR_DISCOUNT = 10;         // Минимальный вес для получения скидки

        // 2. Задаем вес товара (попробуй поменять это значение на 8.0, 10.0 или 15.5)
        double weight = 12.0;

        // 3. Считаем базовую стоимость без скидки
        double totalCost = weight * PRICE_PER_KG;

        // 4. Проверяем условие: попадает ли вес под действие скидки
        if (weight >= MIN_KG_FOR_DISCOUNT) {
            // Рассчитываем сумму скидки и вычитаем её из общей стоимости
            double discountAmount = totalCost * DISCOUNT;
            totalCost = totalCost - discountAmount;

            System.out.println("Вес: " + weight + " кг. Применена скидка 10%!");
            System.out.println("Экономия: " + discountAmount + " руб.");
        } else {
            System.out.println("Вес: " + weight + " кг. Скидка не применяется (нужно от " + MIN_KG_FOR_DISCOUNT + " кг).");
        }

        // 5. Выводим итоговую стоимость
        // (Опционально: можно округлить до 2 знаков после запятой для красоты)
        System.out.println("Итоговая стоимость: " + totalCost + " руб.");
    }
}
