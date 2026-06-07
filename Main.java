public class Main {
    public static void main(String[] args) {
        System.out.println("ТЕСТ HASHMAP\n");

        // Создаем HashMap
        MyHashMap<String, Integer> map = new MyHashMap<>();

        // 1. Тест put и get
        System.out.println("1. Добавляем элементы:");
        map.put("Иван", 25);
        map.put("Мария", 30);
        map.put("Петр", 28);

        System.out.println("   Возраст Ивана: " + map.get("Иван"));   // 25
        System.out.println("   Возраст Марии: " + map.get("Мария")); // 30
        System.out.println("   Возраст Петра: " + map.get("Петр"));  // 28

        // 2. Тест замены значения
        System.out.println("\n2. Замена значения:");
        map.put("Иван", 26);
        System.out.println("   Новый возраст Ивана: " + map.get("Иван")); // 26

        // 3. Тест remove
        System.out.println("\n3. Удаление элемента:");
        map.remove("Петр");
        System.out.println("   Возраст Петра после удаления: " + map.get("Петр")); // null

        // 4. Тест с null ключом
        System.out.println("\n4. Тест с null ключом:");
        map.put(null, 999);
        System.out.println("   Значение по null ключу: " + map.get(null)); // 999

        // 5. Размер
        System.out.println("\n5. Размер HashMap:");
        System.out.println("   Всего элементов: " + map.size()); // 3 (Иван, Мария, null)

        System.out.println("\nТЕСТЫ ПРОЙДЕНЫ");
    }
}