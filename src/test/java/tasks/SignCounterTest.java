package tasks;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SignCounterTest {

    @Test
    void testEmptyArray() {
        assertArrayEquals(new int[]{0, 0, 0}, SignCounter.countSigns(new int[]{}));
    }

    @Test
    void testExample() {
        assertArrayEquals(new int[]{2, 2, 0}, SignCounter.countSigns(new int[]{1, 2, -3, -4}));
    }

    @Test
    void testOnlyZeros() {
        assertArrayEquals(new int[]{0, 0, 3}, SignCounter.countSigns(new int[]{0, 0, 0}));
    }

    @Test
    void testOnlyPositive() {
        assertArrayEquals(new int[]{3, 0, 0}, SignCounter.countSigns(new int[]{5, 10, 7}));
    }

    @Test
    void testOnlyNegative() {
        assertArrayEquals(new int[]{0, 3, 0}, SignCounter.countSigns(new int[]{-5, -10, -7}));
    }

    @Test
    void testMixed() {
        assertArrayEquals(new int[]{2, 1, 3}, SignCounter.countSigns(new int[]{0, 4, -1, 0, 9, 0}));
    }
}
