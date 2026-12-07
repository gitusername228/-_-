package tasks;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ChessCheckTest {

    @Test
    void testSquareColor() {
        assertEquals("тёмная", ChessCheck.squareColor("a1"));
        assertEquals("светлая", ChessCheck.squareColor("h1"));
        assertEquals("тёмная", ChessCheck.squareColor("c1"));
        assertEquals("тёмная", ChessCheck.squareColor("h6"));
        assertEquals("светлая", ChessCheck.squareColor("a8"));
    }

    @Test
    void testBishop() {
        assertTrue(ChessCheck.canMove("слон", "c1", "h6"));
        assertTrue(ChessCheck.canMove("слон", "a1", "h8"));
        assertFalse(ChessCheck.canMove("слон", "c1", "c5"));
        assertFalse(ChessCheck.canMove("слон", "c1", "d1"));
    }

    @Test
    void testRook() {
        assertTrue(ChessCheck.canMove("ладья", "a1", "a8"));
        assertTrue(ChessCheck.canMove("ладья", "a1", "h1"));
        assertFalse(ChessCheck.canMove("ладья", "a1", "b2"));
    }

    @Test
    void testQueen() {
        assertTrue(ChessCheck.canMove("ферзь", "d1", "d8"));
        assertTrue(ChessCheck.canMove("ферзь", "d1", "h5"));
        assertFalse(ChessCheck.canMove("ферзь", "d1", "e3"));
    }

    @Test
    void testKnight() {
        assertTrue(ChessCheck.canMove("конь", "b1", "c3"));
        assertTrue(ChessCheck.canMove("конь", "b1", "a3"));
        assertFalse(ChessCheck.canMove("конь", "b1", "b3"));
    }

    @Test
    void testKing() {
        assertTrue(ChessCheck.canMove("король", "e1", "e2"));
        assertTrue(ChessCheck.canMove("король", "e1", "f2"));
        assertFalse(ChessCheck.canMove("король", "e1", "e3"));
    }

    @Test
    void testSameSquare() {
        assertFalse(ChessCheck.canMove("ферзь", "d4", "d4"));
    }

    @Test
    void testCheckText() {
        assertEquals("c1: тёмная, h6: тёмная, ход допустим", ChessCheck.check("слон", "c1", "h6"));
        assertEquals("c1: тёмная, c4: светлая, ход недопустим", ChessCheck.check("слон", "c1", "c4"));
    }

    @Test
    void testWrongInput() {
        assertThrows(IllegalArgumentException.class, () -> ChessCheck.squareColor("z9"));
        assertThrows(IllegalArgumentException.class, () -> ChessCheck.squareColor("a"));
        assertThrows(IllegalArgumentException.class, () -> ChessCheck.canMove("пешка", "a2", "a3"));
    }
}
