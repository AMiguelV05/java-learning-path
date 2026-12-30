package ej03;

import java.util.Objects;

public class MiHashMap<K, V> {
    private static final int INITIAL_CAPACITY = 16;
    private static final double LOAD_FACTOR = 0.75;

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

    private Nodo<K, V> findNode(K key) {
        Nodo<K, V> current = buckets[index(key)];
        while (current != null) {
            if (current.key.equals(key)) {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        Nodo<K, V>[] oldBuckets = buckets;
        buckets = (Nodo<K, V>[]) new Nodo[oldBuckets.length * 2];
        for (Nodo<K, V> oldBucket : oldBuckets) {
            Nodo<K, V> current = oldBucket;
            while (current != null) {
                Nodo<K, V> next = current.next;
                int newIndex = index(current.key);
                current.next = buckets[newIndex];
                buckets[newIndex] = current;
                current = next;
            }
        }
    }

    public V get(K key) {
        Nodo<K, V> node = findNode(key);
        return node != null ? node.value : null;
    }

    public boolean containsKey(K key) {
        return findNode(key) != null;
    }

    public int size() {
        return size;
    }

    public void put(K key, V value) {
        Nodo<K, V> node = findNode(key);

        if (node == null) {
            int position = index(key);
            Nodo<K, V> newNode = new Nodo<>(key, value);

            newNode.next = buckets[position];
            buckets[position] = newNode;
            size++;
            if (size > buckets.length * LOAD_FACTOR) {
                resize();
            }
        } else {
            node.value = value;
        }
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
