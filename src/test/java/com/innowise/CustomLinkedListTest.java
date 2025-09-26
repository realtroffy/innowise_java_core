package com.innowise;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CustomLinkedListTest {

    private CustomLinkedList<String> list;
    private CustomLinkedList<Integer> intList;

    @BeforeEach
    void setUp() {
        list = new CustomLinkedList<>();
        intList = new CustomLinkedList<>();
    }

    @Test
    void testAddFirstToEmptyList() {
        list.addFirst("A");

        assertEquals(1, list.getSize());
        assertEquals("A", list.getFirst());
        assertEquals("A", list.getLast());
    }

    @Test
    void testAddFirstToNonEmptyList() {
        list.addFirst("A");
        list.addFirst("B");

        assertEquals(2, list.getSize());
        assertEquals("B", list.getFirst());
        assertEquals("A", list.getLast());
    }

    @Test
    void testAddLastToEmptyList() {
        list.addLast("A");

        assertEquals(1, list.getSize());
        assertEquals("A", list.getFirst());
        assertEquals("A", list.getLast());
    }

    @Test
    void testAddLastToNonEmptyList() {
        list.addLast("A");
        list.addLast("B");

        assertEquals(2, list.getSize());
        assertEquals("A", list.getFirst());
        assertEquals("B", list.getLast());
    }

    @Test
    void testAddAtIndexZero() {
        list.addLast("B");
        list.add(0, "A");

        assertEquals(2, list.getSize());
        assertEquals("A", list.getFirst());
        assertEquals("B", list.getLast());
    }

    @Test
    void testAddAtLastIndex() {
        list.addFirst("A");
        list.add(1, "B");

        assertEquals(2, list.getSize());
        assertEquals("A", list.getFirst());
        assertEquals("B", list.getLast());
    }

    @Test
    void testAddAtMiddleIndex() {
        list.addLast("A");
        list.addLast("C");
        list.add(1, "B");

        assertEquals(3, list.getSize());
        assertEquals("A", list.get(0));
        assertEquals("B", list.get(1));
        assertEquals("C", list.get(2));
    }

    @Test
    void testAddAtNegativeIndex() {
        assertThrows(IndexOutOfBoundsException.class, () -> list.add(-1, "A"));
    }

    @Test
    void testAddAtIndexGreaterThanSize() {
        list.addLast("A");
        assertThrows(IndexOutOfBoundsException.class, () -> list.add(2, "B"));
    }

    @Test
    void testGetFirstFromEmptyList() {
        assertThrows(RuntimeException.class, () -> list.getFirst());
    }

    @Test
    void testGetFirstFromNonEmptyList() {
        list.addFirst("A");
        list.addFirst("B");

        assertEquals("B", list.getFirst());
    }

    @Test
    void testGetLastFromEmptyList() {
        assertThrows(RuntimeException.class, () -> list.getLast());
    }

    @Test
    void testGetLastFromNonEmptyList() {
        list.addFirst("A");
        list.addFirst("B");

        assertEquals("A", list.getLast());
    }

    @Test
    void testGetByIndex() {
        list.addLast("A");
        list.addLast("B");
        list.addLast("C");

        assertEquals("A", list.get(0));
        assertEquals("B", list.get(1));
        assertEquals("C", list.get(2));
    }

    @Test
    void testGetByNegativeIndex() {
        list.addLast("A");
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
    }

    @Test
    void testGetByIndexEqualToSize() {
        list.addLast("A");
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(1));
    }

    @Test
    void testRemoveFirstFromEmptyList() {
        assertThrows(RuntimeException.class, () -> list.removeFirst());
    }

    @Test
    void testRemoveFirstFromSingleElementList() {
        list.addFirst("A");
        String removed = list.removeFirst();

        assertEquals("A", removed);
        assertEquals(0, list.getSize());
        assertThrows(RuntimeException.class, () -> list.getFirst());
    }

    @Test
    void testRemoveFirstFromMultipleElementsList() {
        list.addLast("A");
        list.addLast("B");
        list.addLast("C");
        String removed = list.removeFirst();

        assertEquals("A", removed);
        assertEquals(2, list.getSize());
        assertEquals("B", list.getFirst());
        assertEquals("C", list.getLast());
    }

    @Test
    void testRemoveLastFromEmptyList() {
        assertThrows(RuntimeException.class, () -> list.removeLast());
    }

    @Test
    void testRemoveLastFromSingleElementList() {
        list.addFirst("A");
        String removed = list.removeLast();

        assertEquals("A", removed);
        assertEquals(0, list.getSize());
        assertThrows(RuntimeException.class, () -> list.getLast());
    }

    @Test
    void testRemoveLastFromMultipleElementsList() {
        list.addLast("A");
        list.addLast("B");
        list.addLast("C");
        String removed = list.removeLast();

        assertEquals("C", removed);
        assertEquals(2, list.getSize());
        assertEquals("A", list.getFirst());
        assertEquals("B", list.getLast());
    }

    @Test
    void testRemoveByIndexFromMiddle() {
        list.addLast("A");
        list.addLast("B");
        list.addLast("C");
        String removed = list.remove(1);

        assertEquals("B", removed);
        assertEquals(2, list.getSize());
        assertEquals("A", list.get(0));
        assertEquals("C", list.get(1));
    }

    @Test
    void testRemoveByIndexFirst() {
        list.addLast("A");
        list.addLast("B");
        String removed = list.remove(0);

        assertEquals("A", removed);
        assertEquals(1, list.getSize());
        assertEquals("B", list.getFirst());
    }

    @Test
    void testRemoveByIndexLast() {
        list.addLast("A");
        list.addLast("B");
        String removed = list.remove(1);

        assertEquals("B", removed);
        assertEquals(1, list.getSize());
        assertEquals("A", list.getFirst());
    }

    @Test
    void testRemoveByNegativeIndex() {
        list.addLast("A");
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(-1));
    }

    @Test
    void testRemoveByIndexEqualToSize() {
        list.addLast("A");
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(1));
    }

    @Test
    void testComplexScenario() {
        list.addFirst("B");
        list.addFirst("A");
        list.addLast("C");
        list.add(2, "D");

        assertEquals(4, list.getSize());
        assertEquals("A", list.getFirst());
        assertEquals("C", list.getLast());
        assertEquals("D", list.get(2));

        list.removeFirst();
        assertEquals("B", list.getFirst());

        list.removeLast();
        assertEquals("D", list.getLast());

        list.remove(1);
        assertEquals(1, list.getSize());
        assertEquals("B", list.getFirst());
    }

    @Test
    void testIntegerList() {
        intList.addFirst(1);
        intList.addLast(2);
        intList.add(1, 3);

        assertEquals(3, intList.getSize());
        assertEquals(1, intList.get(0));
        assertEquals(3, intList.get(1));
        assertEquals(2, intList.get(2));
    }

    @Test
    void testEmptyListSize() {
        assertEquals(0, list.getSize());
    }

    @Test
    void testSizeAfterMultipleOperations() {
        assertEquals(0, list.getSize());

        list.addFirst("A");
        assertEquals(1, list.getSize());

        list.addLast("B");
        assertEquals(2, list.getSize());

        list.removeFirst();
        assertEquals(1, list.getSize());

        list.removeLast();
        assertEquals(0, list.getSize());
    }

    @Test
    void testAddMultipleElementsAndCheckOrder() {
        for (int i = 0; i < 100; i++) {
            list.addLast("Element" + i);
        }

        assertEquals(100, list.getSize());
        assertEquals("Element0", list.getFirst());
        assertEquals("Element99", list.getLast());
        assertEquals("Element50", list.get(50));
    }

    @Test
    void testRemoveAllElements() {
        list.addLast("A");
        list.addLast("B");
        list.addLast("C");

        list.removeFirst();
        list.removeLast();
        list.remove(0);

        assertEquals(0, list.getSize());
        assertThrows(RuntimeException.class, () -> list.getFirst());
        assertThrows(RuntimeException.class, () -> list.getLast());
    }
}
