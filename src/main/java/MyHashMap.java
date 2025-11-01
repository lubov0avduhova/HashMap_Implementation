public class MyHashMap<K, V> {
    private static final int DEFAULT_CAPACITY = 16;

    private int size;
    private Node<K, V>[] table;

    @SuppressWarnings("unchecked")
    public MyHashMap() {
        table = (Node<K, V>[]) new Node[DEFAULT_CAPACITY];
        size = 0;
    }

    public void put(K key, V value) {
        if (key == null) {
            throw new IllegalArgumentException("В данной реализации нельзя null");
        }

        int index = Math.abs(key.hashCode() % table.length);

        if (table[index] == null) {
            table[index] = new Node<>(key, value);
            size++;
            return;
        }


        Node<K, V> current = table[index];
        Node<K, V> last = null;

        while (current != null) {
            if (current.key.equals(key)) {

                current.setValue(value);
                return;
            } else {
                last = current;
                current = current.next;
            }
        }

        if (last != null) {
            last.next = new Node<>(key, value);
        }

        size++;
    }


    public V get(K key) {
        if (key == null) {
            throw new IllegalArgumentException("В данной реализации нельзя null");
        }

        int index = Math.abs(key.hashCode() % table.length);

        Node<K, V> current = table[index];

        if (current == null) {
            return null;
        } else {
            while (current != null) {
                if (current.key.equals(key)) {
                    return current.value;
                } else {
                    current = current.next;
                }
            }
        }

        return null;
    }

    public V remove(K key) {
        if (key == null) {
            throw new IllegalArgumentException("В данной реализации нельзя null");
        }

        int index = Math.abs(key.hashCode() % table.length);
        Node<K, V> current = table[index];
        Node<K, V> previous = null;

        while (current != null) {
            if (current.key.equals(key)) {

                V oldValue = current.value;

                if (previous == null) {
                    table[index] = current.next;
                } else {
                    previous.next = current.next;
                }

                size--;
                return oldValue;
            }
            previous = current;
            current = current.next;
        }

        return null;
    }


    private static class Node<K, V> {
        private K key;
        private V value;
        private Node<K, V> next;

        public Node(K key, V value) {
            this.key = key;
            this.value = value;
        }

        public void setValue(V value) {
            this.value = value;
        }
    }
}
