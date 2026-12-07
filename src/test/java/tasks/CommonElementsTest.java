package tasks;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CommonElementsTest {

    @Test
    void testEmptyLists() {
        assertEquals(0, CommonElements.countCommon(new int[]{}, new int[]{}));
        assertEquals(0, CommonElements.countCommon(new int[]{1, 2}, new int[]{}));
        assertEquals(0, CommonElements.countCommon(new int[]{}, new int[]{1, 2}));
    }

    @Test
    void testExample() {
        assertEquals(2, CommonElements.countCommon(new int[]{4, 8, 12}, new int[]{2, 8, 12, 16}));
    }

    @Test
    void testNoCommon() {
        assertEquals(0, CommonElements.countCommon(new int[]{1, 3, 5}, new int[]{2, 4, 6}));
    }

    @Test
    void testAllCommon() {
        assertEquals(3, CommonElements.countCommon(new int[]{1, 2, 3}, new int[]{1, 2, 3}));
    }

    @Test
    void testDifferentLength() {
        assertEquals(1, CommonElements.countCommon(new int[]{10}, new int[]{1, 5, 10, 20, 30}));
        assertEquals(1, CommonElements.countCommon(new int[]{1, 5, 10, 20, 30}, new int[]{30}));
    }
}
