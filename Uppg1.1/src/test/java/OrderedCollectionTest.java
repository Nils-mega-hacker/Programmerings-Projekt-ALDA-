package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class OrderedCollectionTest {

    @Test
    void testInsertSingleElement() {
        OrderedCollection<Integer> c = new OrderedCollection<>();

        c.insert(5);

        assertEquals(5, c.findMin());
        assertEquals(5, c.findMax());
    }

    @Test
    void testInsertMaintainsOrder() {
        OrderedCollection<Integer> c = new OrderedCollection<>();

        c.insert(10);
        c.insert(3);
        c.insert(7);
        c.insert(1);

        assertEquals(1, c.findMin());
        assertEquals(10, c.findMax());
    }

    @Test
    void testInsertAscendingOrder() {
        OrderedCollection<Integer> c = new OrderedCollection<>();

        c.insert(1);
        c.insert(2);
        c.insert(3);
        c.insert(4);

        assertEquals(1, c.findMin());
        assertEquals(4, c.findMax());
    }

    @Test
    void testInsertDescendingOrder() {
        OrderedCollection<Integer> c = new OrderedCollection<>();

        c.insert(9);
        c.insert(7);
        c.insert(5);
        c.insert(3);

        assertEquals(3, c.findMin());
        assertEquals(9, c.findMax());
    }

    @Test
    void testInsertDuplicates() {
        OrderedCollection<Integer> c = new OrderedCollection<>();

        c.insert(5);
        c.insert(5);
        c.insert(5);

        assertEquals(5, c.findMin());
        assertEquals(5, c.findMax());
    }

    @Test
    void testDeleteFirstElement() {
        OrderedCollection<Integer> c = new OrderedCollection<>();

        c.insert(1);
        c.insert(2);
        c.insert(3);

        c.delete(1);

        assertEquals(2, c.findMin());
    }

    @Test
    void testDeleteLastElement() {
        OrderedCollection<Integer> c = new OrderedCollection<>();

        c.insert(1);
        c.insert(2);
        c.insert(3);

        c.delete(3);

        assertEquals(2, c.findMax());
    }

    @Test
    void testDeleteMiddleElement() {
        OrderedCollection<Integer> c = new OrderedCollection<>();

        c.insert(1);
        c.insert(2);
        c.insert(3);

        c.delete(2);

        assertEquals(1, c.findMin());
        assertEquals(3, c.findMax());
    }

    @Test
    void testDeleteOnlyElement() {
        OrderedCollection<Integer> c = new OrderedCollection<>();

        c.insert(8);
        c.delete(8);

        assertTrue(c.isEmpty());
    }

    @Test
    void testDeleteNonExistingValue() {
        OrderedCollection<Integer> c = new OrderedCollection<>();

        c.insert(1);
        c.insert(2);

        assertThrows(IllegalArgumentException.class, () -> {
            c.delete(5);
        });
    }

    @Test
    void testMakeEmpty() {
        OrderedCollection<Integer> c = new OrderedCollection<>();

        c.insert(1);
        c.insert(2);
        c.insert(3);

        c.makeEmpty();

        assertTrue(c.isEmpty());
    }

    @Test
    void testMultipleInsertDelete() {
        OrderedCollection<Integer> c = new OrderedCollection<>();

        c.insert(10);
        c.insert(2);
        c.insert(7);
        c.insert(1);
        c.insert(9);

        c.delete(7);
        c.delete(1);

        assertEquals(2, c.findMin());
        assertEquals(10, c.findMax());
    }

    @Test
    void testInsertAfterDelete() {
        OrderedCollection<Integer> c = new OrderedCollection<>();

        c.insert(5);
        c.insert(10);
        c.insert(15);

        c.delete(10);

        c.insert(7);

        assertEquals(5, c.findMin());
        assertEquals(15, c.findMax());
    }

    @Test
    void testLargeNumberOfInsertions() {
        OrderedCollection<Integer> c = new OrderedCollection<>();

        for(int i = 100; i >= 1; i--){
            c.insert(i);
        }

        assertEquals(1, c.findMin());
        assertEquals(100, c.findMax());
    }

}