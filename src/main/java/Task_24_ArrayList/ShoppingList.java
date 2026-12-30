package Task_24_ArrayList;

import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.Collections;

public class ShoppingList {

    private final ArrayList<String> items;

    public ShoppingList() {
        this.items = new ArrayList<>();
    }

    public void addItem(String item) {
        items.add(item);
    }

   public void removeAllOccurrencesV2(String target) {
        // Удаляем все элементы, которые равны target
        items.removeIf(item -> item.equals(target));
    }

    public void showList() {
        System.out.println("Список покупок: " + items);
    }

    public static void main(String[] args) {
        ShoppingList list = new ShoppingList();

        // Добавляем товары (намеренно с повторами)
        list.addItem("Молоко");
        list.addItem("Хлеб");
        list.addItem("Молоко");
        list.addItem("Яблоки");
        list.addItem("Молоко");
        list.addItem("Сыр");
        list.addItem("Молоко");

        System.out.println("--- Исходный список ---");
        list.showList();

        // Удаляем все вхождения "Молоко"
        System.out.println("\n--- Удаляем все 'Молоко' ---");
        list.removeAllOccurrencesV2("Молоко");
        list.showList();

        // Попробуем удалить то, чего нет в списке
        System.out.println("\n--- Удаляем 'Бананы' (которых нет) ---");
        list.removeAllOccurrencesV2("Бананы");
        list.showList();
    }
}
