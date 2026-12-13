package lab7;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RingDequeTest {

    @Test
    void newDequeIsEmpty() {
        RingDeque deque = new RingDeque(3);
        assertTrue(deque.isEmpty());
        assertFalse(deque.isFull());
        assertEquals(0, deque.size());
    }

    @Test
    void readingAndRemovingFromEmptyDequeThrows() {
        RingDeque deque = new RingDeque(3);
        assertThrows(IllegalStateException.class, () -> deque.removeFirst());
        assertThrows(IllegalStateException.class, () -> deque.removeLast());
        assertThrows(IllegalStateException.class, () -> deque.first());
        assertThrows(IllegalStateException.class, () -> deque.last());
    }

    @Test
    void addLastAndRemoveFirstWorkAsQueue() {
        RingDeque deque = new RingDeque(3);
        deque.addLast("a");
        deque.addLast("b");
        deque.addLast("c");
        assertEquals("a", deque.removeFirst());
        assertEquals("b", deque.removeFirst());
        assertEquals("c", deque.removeFirst());
        assertTrue(deque.isEmpty());
    }

    @Test
    void addFirstAndRemoveFirstWorkAsStack() {
        RingDeque deque = new RingDeque(3);
        deque.addFirst("a");
        deque.addFirst("b");
        deque.addFirst("c");
        assertEquals("c", deque.removeFirst());
        assertEquals("b", deque.removeFirst());
        assertEquals("a", deque.removeFirst());
    }

    @Test
    void removeLastTakesFromTheEnd() {
        RingDeque deque = new RingDeque(3);
        deque.addLast("a");
        deque.addLast("b");
        deque.addLast("c");
        assertEquals("c", deque.removeLast());
        assertEquals("b", deque.removeLast());
        assertEquals("a", deque.removeLast());
    }

    @Test
    void firstAndLastDoNotRemoveElements() {
        RingDeque deque = new RingDeque(5);
        deque.addFirst("b");
        deque.addFirst("a");
        deque.addLast("c");
        assertEquals("a", deque.first());
        assertEquals("c", deque.last());
        assertEquals(3, deque.size());
    }

    @Test
    void dequeBecomesFull() {
        RingDeque deque = new RingDeque(2);
        deque.addLast("a");
        assertFalse(deque.isFull());
        deque.addLast("b");
        assertTrue(deque.isFull());
    }

    @Test
    void addingToFullDequeThrowsAndKeepsData() {
        RingDeque deque = new RingDeque(2);
        deque.addLast("a");
        deque.addLast("b");
        assertThrows(IllegalStateException.class, () -> deque.addLast("c"));
        assertThrows(IllegalStateException.class, () -> deque.addFirst("c"));
        assertEquals(2, deque.size());
        assertEquals("a", deque.first());
        assertEquals("b", deque.last());
    }

    @Test
    void addLastWrapsAroundTheArray() {
        RingDeque deque = new RingDeque(3);
        deque.addLast("a");
        deque.addLast("b");
        deque.addLast("c");
        assertEquals("a", deque.removeFirst());
        deque.addLast("d");
        assertEquals("b", deque.removeFirst());
        assertEquals("c", deque.removeFirst());
        assertEquals("d", deque.removeFirst());
    }

    @Test
    void addFirstWrapsAroundTheArray() {
        RingDeque deque = new RingDeque(3);
        deque.addLast("b");
        deque.addFirst("a");
        deque.addLast("c");
        assertEquals("a", deque.first());
        assertEquals("c", deque.last());
        assertEquals("a", deque.removeFirst());
        assertEquals("b", deque.removeFirst());
        assertEquals("c", deque.removeFirst());
    }

    @Test
    void indexesCanGoAroundManyTimes() {
        RingDeque deque = new RingDeque(3);
        for (int i = 0; i < 10; i++) {
            deque.addLast("w" + i);
            assertEquals("w" + i, deque.removeFirst());
        }
        assertTrue(deque.isEmpty());
        for (int i = 0; i < 10; i++) {
            deque.addFirst("w" + i);
            assertEquals("w" + i, deque.removeLast());
        }
        assertTrue(deque.isEmpty());
    }

    @Test
    void defaultCapacityIs500() {
        RingDeque deque = new RingDeque();
        for (int i = 0; i < 500; i++) {
            deque.addLast("w" + i);
        }
        assertTrue(deque.isFull());
        assertThrows(IllegalStateException.class, () -> deque.addLast("extra"));
        assertEquals(500, deque.size());
    }

    @Test
    void wrongWordsAreForbidden() {
        RingDeque deque = new RingDeque(3);
        assertThrows(IllegalArgumentException.class, () -> deque.addLast(null));
        assertThrows(IllegalArgumentException.class, () -> deque.addLast(""));
        assertThrows(IllegalArgumentException.class, () -> deque.addFirst("two words"));
        assertEquals(0, deque.size());
    }

    @Test
    void capacityMustBePositive() {
        assertThrows(IllegalArgumentException.class, () -> new RingDeque(0));
        assertThrows(IllegalArgumentException.class, () -> new RingDeque(-1));
    }
}
