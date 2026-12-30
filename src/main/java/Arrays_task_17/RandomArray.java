package Arrays_task_17;

import java.util.Random;
import java.util.Arrays;

public class RandomArray {
    public static void main(String[] args) {
        int length = 10;
        int[] nums = new int[length];

        Random random = new Random(); // создаем объект класса Random

        for (int i = 0; i < length; i++) {
            // заполняем каждый элемент случайным числом от 1 до 100
            nums[i] = random.nextInt(100) + 1;
        }
        // выводим массив на экран
        System.out.println("Наш массив:" + Arrays.toString(nums));

        //Инициализируем переменные для вычислений
        int sum = 0;
        int max = nums[0];
        int min = nums[0];
        int evenCount = 0; // счётчик чётных чисел
        int oddCount = 0;  // счётчик нечётных чисел

        //Проходим по массиву для сбора статистики
        for (int i = 0; i < length; i++) {
            sum += nums[i]; // Добавляем текущий элемент к сумме

            if (nums[i] > max) {
                max = nums[i]; // Если нашли число больше текущего максимума, обновляем его
            }
            if (nums[i] < min) {
                min = nums[i]; // Если нашли число меньше текущего минимума, обновляем его
            }
            // Проверка на чётность: если остаток от деления на 2 равен 0 — число чётное
            if (nums[i] % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }

        //Вычисляем среднее значение
        //Приводим sum к типу double, чтобы избежать потери дробной части при целочисленном делении
        double average = (double) sum / length;

        //Выводим результаты
        System.out.println("Сумма элементов = " + sum);
        System.out.println("Среднее значение = " + average);
        System.out.println("Максимальный элемент = " + max);
        System.out.println("Минимальный элемент = " + min);
        System.out.println("Количество чётных чисел: " + evenCount);
        System.out.println("Количество нечётных чисел: " + oddCount);

        // Разворачиваем массив (in-place, без создания нового)
        for (int i = 0, j = length - 1; i < j; i++, j--) {
            int temp = nums[i];   // сохраняем левый элемент во временную переменную
            nums[i] = nums[j];    // записываем правый элемент на место левого
            nums[j] = temp;       // записываем сохранённый левый элемент на место правого
        }
            //Выводим развёрнутый массив
            System.out.println("Развёрнутый массив: " + Arrays.toString(nums));
        //Сортируем массив по возрастанию
        Arrays.sort(nums);
        System.out.println("Отсортированный массив: " + Arrays.toString(nums));
    }
}

