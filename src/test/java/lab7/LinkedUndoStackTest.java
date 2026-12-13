package lab7;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LinkedUndoStackTest {

    @Test
    void newStackIsEmpty() {
        LinkedUndoStack stack = new LinkedUndoStack();
        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
    }

    @Test
    void popFromEmptyStackThrows() {
        LinkedUndoStack stack = new LinkedUndoStack();
        assertThrows(IllegalStateException.class, () -> stack.pop());
    }

    @Test
    void topOfEmptyStackThrows() {
        LinkedUndoStack stack = new LinkedUndoStack();
        assertThrows(IllegalStateException.class, () -> stack.top());
    }

    @Test
    void pushMakesStackNotEmpty() {
        LinkedUndoStack stack = new LinkedUndoStack();
        stack.push("copy");
        assertFalse(stack.isEmpty());
        assertEquals(1, stack.size());
    }

    @Test
    void topShowsLastPushedAndDoesNotRemoveIt() {
        LinkedUndoStack stack = new LinkedUndoStack();
        stack.push("copy");
        stack.push("paste");
        assertEquals("paste", stack.top());
        assertEquals("paste", stack.top());
        assertEquals(2, stack.size());
    }

    @Test
    void popReturnsElementsInReverseOrder() {
        LinkedUndoStack stack = new LinkedUndoStack();
        stack.push("first");
        stack.push("second");
        stack.push("third");
        assertEquals("third", stack.pop());
        assertEquals("second", stack.pop());
        assertEquals("first", stack.pop());
    }

    @Test
    void sizeChangesWithPushAndPop() {
        LinkedUndoStack stack = new LinkedUndoStack();
        stack.push("a");
        stack.push("b");
        stack.push("c");
        assertEquals(3, stack.size());
        stack.pop();
        assertEquals(2, stack.size());
        stack.pop();
        stack.pop();
        assertEquals(0, stack.size());
    }

    @Test
    void stackIsEmptyAfterPoppingLastElementAndThenThrows() {
        LinkedUndoStack stack = new LinkedUndoStack();
        stack.push("only");
        assertEquals("only", stack.pop());
        assertTrue(stack.isEmpty());
        assertThrows(IllegalStateException.class, () -> stack.pop());
        assertThrows(IllegalStateException.class, () -> stack.top());
    }

    @Test
    void stackWorksAgainAfterBeingEmptied() {
        LinkedUndoStack stack = new LinkedUndoStack();
        stack.push("a");
        stack.pop();
        stack.push("b");
        assertEquals("b", stack.top());
        assertEquals(1, stack.size());
    }

    @Test
    void sameValuesCanBePushedTwice() {
        LinkedUndoStack stack = new LinkedUndoStack();
        stack.push("undo");
        stack.push("undo");
        assertEquals(2, stack.size());
        assertEquals("undo", stack.pop());
        assertEquals("undo", stack.pop());
    }

    @Test
    void stackHasNoCapacityLimit() {
        LinkedUndoStack stack = new LinkedUndoStack();
        for (int i = 0; i < 100000; i++) {
            stack.push("cmd" + i);
        }
        assertEquals(100000, stack.size());
        assertEquals("cmd99999", stack.top());
        for (int i = 0; i < 100000; i++) {
            stack.pop();
        }
        assertTrue(stack.isEmpty());
    }

    @Test
    void nullIsForbidden() {
        LinkedUndoStack stack = new LinkedUndoStack();
        assertThrows(IllegalArgumentException.class, () -> stack.push(null));
    }

    @Test
    void emptyStringIsForbidden() {
        LinkedUndoStack stack = new LinkedUndoStack();
        assertThrows(IllegalArgumentException.class, () -> stack.push(""));
    }

    @Test
    void stringWithSpacesIsForbidden() {
        LinkedUndoStack stack = new LinkedUndoStack();
        assertThrows(IllegalArgumentException.class, () -> stack.push(" "));
        assertThrows(IllegalArgumentException.class, () -> stack.push("two words"));
        assertThrows(IllegalArgumentException.class, () -> stack.push("tab\there"));
    }

    @Test
    void wrongPushDoesNotChangeStack() {
        LinkedUndoStack stack = new LinkedUndoStack();
        stack.push("ok");
        assertThrows(IllegalArgumentException.class, () -> stack.push("bad value"));
        assertEquals(1, stack.size());
        assertEquals("ok", stack.top());
    }
}
