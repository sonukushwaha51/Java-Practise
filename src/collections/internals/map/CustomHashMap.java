package collections.internals.map;

import java.util.Objects;

public class CustomHashMap<K, V> {

    private static class Node<K,V> {

        int hash;
        private K key;

        private V value;

        private Node<K,V> next;

        Node(int hash, K key, V value) {
            this.hash = hash;
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }

    private int size;

    private int currentIndex;

    private Node<K,V>[] buckets;

    public CustomHashMap(int size) {
        this.size = size;
        buckets = new Node[size];
    }

    public CustomHashMap() {
        this(16);
    }

    public V put(K key, V value) {
        int index = index(key);
        Node<K, V> newNode = new Node<>(hash(key), key, value);
        Node<K,V> current = buckets[index];
        while (current != null) {
            current = current.next;
            if (Objects.equals(current.key, key)) {
                V oldValue = current.value;
                current.value = value;
                return oldValue;
            }
        }
        current.next = newNode;

        return value;
    }

    int hash(K key) {
        int hash = key.hashCode();
        return hash ^ (hash >>> 16);
    }

    private int index(K key) {
        if (key == null) return 0;
        int hash = hash(key);
        return (size - 1) & hash;
    }

    public V get(K key) {
        return null;
    }

    public V remove(K key) {
        return null;
    }

    public int size() {
        return currentIndex;
    }

}
