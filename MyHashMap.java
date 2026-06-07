/**Реализация HashMap*/

public class MyHashMap<K, V> {

    // КЛЮЧ - ЗНАЧЕНИЕ
    static class Node<K, V> {
        K key;
        V value;
        Node<K, V> next;

        Node(K key, V value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }

    // МАССИВ ВЕШАЛОК
    private Node<K, V>[] buckets;
    private int size;  // кол-во элементов внутри

    // КОНСТРУКТОР
    @SuppressWarnings("unchecked")
    public MyHashMap() {
        buckets = (Node<K, V>[]) new Node[16];  // 16 вешалок
        size = 0;
    }

    // НОМЕР ВЕШАЛКИ
    private int getIndex(K key) {
        if (key == null) return 0;
        return Math.abs(key.hashCode()) % buckets.length;
    }

    // СРАВНЕНИЕ КЛЮЧЕЙ
    private boolean isEqual(K key1, K key2) {
        if (key1 == null && key2 == null) return true;
        if (key1 == null || key2 == null) return false;
        return key1.equals(key2);
    }

    // МЕТОД PUT
    public void put(K key, V value) {
        int index = getIndex(key);

        // пусто
        if (buckets[index] == null) {
            buckets[index] = new Node<>(key, value);
            size++;
            return;
        }

        // не пусто
        Node<K, V> current = buckets[index];
        Node<K, V> prev = null;

        while (current != null) {
            if (isEqual(key, current.key)) {
                current.value = value;
                return;
            }
            prev = current;
            current = current.next;
        }

            prev.next = new Node<>(key, value);
        size++;
    }

    // МЕТОД GET
    public V get(K key) {
        int index = getIndex(key);
        Node<K, V> current = buckets[index];

        while (current != null) {
            if (isEqual(key, current.key)) {
                return current.value;
            }
            current = current.next;
        }

        return null;
    }

    // МЕТОД REMOVE
    public V remove(K key) {
        int index = getIndex(key);
        Node<K, V> current = buckets[index];
        Node<K, V> prev = null;

        while (current != null) {
            if (isEqual(key, current.key)) {
                if (prev == null) {
                    buckets[index] = current.next;
                } else {
                    prev.next = current.next;
                }
                size--;
                return current.value;
            }
            prev = current;
            current = current.next;
        }

        return null;
    }

    // ВСПОМОГАТЕЛЬНЫЕ МЕТОДЫ
    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}