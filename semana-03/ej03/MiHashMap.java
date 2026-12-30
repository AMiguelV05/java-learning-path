package ej03;

import java.util.Objects;

/**
 * Implementación de un mapa basado en una tabla hash que almacena pares de clave y valor.
 *
 * <p>Las colisiones se resuelven mediante encadenamiento separado,
 * utilizando listas enlazadas para almacenar múltiples entradas en un mismo bucket.
 *
 * <p>La capacidad inicial es de 16 buckets y se duplica cuando el número de entradas supera el 75% de la capacidad actual.
 * Al aumentar la capacidad, las entradas existentes se redistribuyen entre los nuevos buckets.
 *
 * <p>Se permiten valores nulos, pero no claves nulas.
 * Las operaciones que reciben una clave nula lanzan una
 * {@link NullPointerException}.
 *
 * @param <K> el tipo de las claves almacenadas en el mapa
 * @param <V> el tipo de los valores asociados a las claves
 */
public class MiHashMap<K, V> {
    private static final int INITIAL_CAPACITY = 16;
    private static final double LOAD_FACTOR = 0.75;

    private static class Node<K, V> {
        private final K key;
        private V value;
        private Node<K, V> next;

        public Node(K key, V value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }

    @SuppressWarnings("unchecked")
    private Node<K, V>[] buckets = (Node<K, V>[]) new Node[INITIAL_CAPACITY];
    private int size;

    private int index(K key) {
        int hash = Objects.requireNonNull(key, "key cannot be null").hashCode();
        return hash & (buckets.length - 1);
    }

    private Node<K, V> findNode(K key) {
        Node<K, V> current = buckets[index(key)];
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
        Node<K, V>[] oldBuckets = buckets;
        buckets = (Node<K, V>[]) new Node[oldBuckets.length * 2];
        for (Node<K, V> oldBucket : oldBuckets) {
            Node<K, V> current = oldBucket;
            while (current != null) {
                Node<K, V> next = current.next;
                int newIndex = index(current.key);
                current.next = buckets[newIndex];
                buckets[newIndex] = current;
                current = next;
            }
        }
    }

    /**
     * Devuelve el valor asociado a la clave especificada.
     *
     * <p>Un resultado de {@code null} puede indicar que la clave no existe en el mapa o que tiene un valor asociado de
     * {@code null}. El método {@link #containsKey(Object)} permite
     * distinguir entre ambos casos.
     *
     * @param key la clave cuyo valor asociado se desea obtener
     * @return el valor asociado a la clave, o {@code null} si la clave no existe o su valor asociado es {@code null}
     * @throws NullPointerException si la clave especificada es null
     */
    public V get(K key) {
        Node<K, V> node = findNode(key);
        return node != null ? node.value : null;
    }

    /**
     * Indica si el mapa contiene la clave especificada.
     *
     * <p>Una clave se considera presente incluso si su valor asociado es {@code null}.
     *
     * @param key la clave cuya presencia se desea comprobar
     * @return {@code true} si el mapa contiene la clave;
     *         {@code false} en caso contrario
     * @throws NullPointerException si la clave especificada es null
     */
    public boolean containsKey(K key) {
        return findNode(key) != null;
    }

    /**
     * Devuelve el número de entradas almacenadas en el mapa.
     *
     * <p>El tamaño incluye las entradas cuyo valor asociado es {@code null}.
     *
     * @return {@code int} el número de entradas almacenadas en el mapa
     */
    public int size() {
        return size;
    }

    /**
     * Asocia el valor especificado con la clave indicada en el mapa.
     *
     * <p>Si la clave ya existe, se reemplaza su valor asociado.
     * De lo contrario, se inserta una nueva entrada y se incrementa el tamaño del mapa.
     *
     * <p>Si el número de entradas supera el factor de carga establecido,
     * se duplica la capacidad de la tabla y se redistribuyen las entradas.
     *
     * @param key la clave con la que se asociará el valor
     * @param value el valor que se asociará a la clave, puede ser {@code null}
     * @throws NullPointerException si la clave especificada es {@code null}
     */
    public void put(K key, V value) {
        Node<K, V> node = findNode(key);

        if (node == null) {
            int position = index(key);
            Node<K, V> newNode = new Node<>(key, value);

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

    /**
     * Elimina la entrada asociada a la clave especificada del mapa.
     *
     * <p>Si la clave existe, se elimina la entrada y se decrementa el tamaño del mapa.
     * Si no existe, el mapa permanece sin cambios.
     *
     * <p>Un resultado de {@code null} puede indicar que la clave no existía o que su valor asociado era {@code null}.
     * El método {@link #containsKey(Object)} permite distinguir entre ambos casos antes de realizar la eliminación.
     *
     * @param key la clave de la entrada que se desea eliminar
     * @return el valor previamente asociado a la clave, o {@code null}
     *         si la clave no existe o su valor asociado es {@code null}
     * @throws NullPointerException si la clave especificada es {@code null}
     */
    public V remove(K key) {
        int position = index(key);
        Node<K, V> current = buckets[position];
        Node<K, V> previous = null;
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
