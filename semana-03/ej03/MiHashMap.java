package ej03;

import java.util.Objects;

public class MiHashMap<K, V> {
    private static final int INITIAL_CAPACITY = 16;

    private static class Nodo<K, V> {
        private final K key;
        private V value;
        private Nodo<K, V> next;

        public Nodo(K key, V value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }

    @SuppressWarnings("unchecked")
    private Nodo<K, V>[] buckets = (Nodo<K, V>[]) new Nodo[INITIAL_CAPACITY];
    private int size;

    private int index(K key) {
        int hash = Objects.requireNonNull(key, "key cannot be null").hashCode();
        return hash & (buckets.length - 1);
    }

    public V get(K key) {
        Nodo<K, V> current = buckets[index(key)];
        while (current != null) {
            if (current.key.equals(key)) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    public void put(K key, V value) {
        int position = index(key);
        Nodo<K, V> current = buckets[position];
        while (current != null) {
            if (current.key.equals(key)) {
                current.value = value;
                return;
            }
            current = current.next;
        }

        Nodo<K, V> newNode = new Nodo<>(key, value);
        newNode.next = buckets[position];
        buckets[position] = newNode;
        size++;
    }

    public int size() {
        return size;
    }

    public boolean containsKey(K key) {
        Nodo<K, V> current = buckets[index(key)];
        while (current != null) {
            if (current.key.equals(key)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public V remove(K key) {
        int position = index(key);
        Nodo<K, V> current = buckets[position];
        Nodo<K, V> previous = null;
        while (current != null) {
            if (current.key.equals(key)) {
                if (previous == null) {
                    buckets[position] = current.next;

                } else {
                    previous.next = current.next;
                }
                size--;
                return current.value;
            }
            previous = current;
            current = current.next;
        }
        return null;
    }
}
