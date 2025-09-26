package com.innowise;

public class CustomLinkedList<T> {

    private int size;
    private Node<T> first;
    private Node<T> last;

    private static class Node<T> {
        T item;
        Node<T> next;
        Node<T> prev;

        Node(T item, Node<T> next, Node<T> prev) {
            this.item = item;
            this.next = next;
            this.prev = prev;
        }
    }

    public int getSize() {
        return size;
    }

    public void addFirst(T item) {
        if (first == null) {
            first = new Node<>(item, null, null);
            last = first;
        } else {
            Node<T> newNode = new Node<>(item, first, null);
            first.prev = newNode;
            first = newNode;
        }
        size++;
    }

    public void addLast(T item) {
        if (last == null) {
            last = new Node<>(item, null, null);
            first = last;
        } else {
            Node<T> newNode = new Node<>(item, null, last);
            last.next = newNode;
            last = newNode;
        }
        size++;
    }

    public void add(int index, T item) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Cannot add at index " + index + "; size is " + size);
        }

        if (index == 0) {
            addFirst(item);
            return;
        }

        if (index == size) {
            addLast(item);
            return;
        }

        Node<T> current = first;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        Node<T> newNode = new Node<>(item, current, current.prev);
        current.prev.next = newNode;
        current.prev = newNode;
        size++;
    }

    public T getFirst() {
        if (first == null) {
            throw new IllegalStateException("Cannot get first element; list is empty");
        }
        return first.item;
    }

    public T getLast() {
        if (last == null) {
            throw new IllegalStateException("Cannot get last element; list is empty");
        }
        return last.item;
    }

    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index " + index + " is out of bounds; size is " + size);
        }

        Node<T> current = first;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        return current.item;
    }

    public T removeFirst() {
        if (first == null) {
            throw new IllegalStateException("Cannot remove first element; list is empty");
        }

        T item = first.item;

        if (size == 1) {
            first = null;
            last = null;
        } else {
            first = first.next;
            first.prev = null;
        }

        size--;
        return item;
    }

    public T removeLast() {
        if (last == null) {
            throw new IllegalStateException("Cannot remove last element; list is empty");
        }

        T item = last.item;

        if (size == 1) {
            first = null;
            last = null;
        } else {
            last = last.prev;
            last.next = null;
        }

        size--;
        return item;
    }

    public T remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Cannot remove at index " + index + "; size is " + size);
        }

        if (index == 0) {
            return removeFirst();
        }

        if (index == size - 1) {
            return removeLast();
        }

        Node<T> current = first;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        T item = current.item;

        current.prev.next = current.next;
        current.next.prev = current.prev;

        current.item = null;
        current.prev = null;
        current.next = null;

        size--;
        return item;
    }
}
