package collections.internals.list;

public class CustomLinkedList<T> {

    private static class Node<T> {

        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node<T> head;

    private Node<T> tail;

    private int size;

    public boolean add(T data) {
        addLast(data);
        return true;
    }

    public void addFirst(T data) {

        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.next = head;
            head = newNode;
        }
        size++;

    }

    public void addLast(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    public int size() {
        return size;
    }

    public T get(int index) {
        Node<T> current = head;
        for (int i = 0; i < index; i++) {
            if (current.next != null) {
                current = current.next;
            }
        }

        return current.data;
    }

    public T remove(int index) {
        Node<T> current  = head;
        for (int i = 0; i < index; i++) {
            current.next = current;
        }
        Node<T> removed = current.next;
        current.next = removed.next;
        size--;
        T removedData = removed.data;
        removed.next = null;
        removed.data = null;
        return removedData;
    }

    public void removeFirst() {
    }

    public void removeLast() {
    }



    // Print LinkedList
    @Override
    public String toString() {

        StringBuilder result = new StringBuilder("[");
        Node<T> current = head;

        while (current != null) {

            result.append(current.data);

            if (current.next != null) {
                result.append(", ");
            }

            current = current.next;
        }

        result.append("]");

        return result.toString();
    }
}
