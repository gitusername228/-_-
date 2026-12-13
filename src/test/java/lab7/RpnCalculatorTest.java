package lab7;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RpnCalculatorTest {

    @Test
    void singleNumberIsTheResult() {
        assertEquals("42", RpnCalculator.evaluate("42"));
        assertEquals("-5", RpnCalculator.evaluate("-5"));
        assertEquals("0", RpnCalculator.evaluate("0"));
    }

    @Test
    void addition() {
        assertEquals("7", RpnCalculator.evaluate("3 4 +"));
    }

    @Test
    void subtractionKeepsOperandOrder() {
        assertEquals("2", RpnCalculator.evaluate("5 3 -"));
        assertEquals("-2", RpnCalculator.evaluate("3 5 -"));
    }

    @Test
    void multiplication() {
        assertEquals("6", RpnCalculator.evaluate("2 3 *"));
        assertEquals("-6", RpnCalculator.evaluate("2 -3 *"));
    }

    @Test
    void divisionKeepsOperandOrder() {
        assertEquals("2", RpnCalculator.evaluate("6 3 /"));
        assertEquals("0", RpnCalculator.evaluate("0 5 /"));
    }

    @Test
    void divisionRoundsTowardZero() {
        assertEquals("3", RpnCalculator.evaluate("7 2 /"));
        assertEquals("-3", RpnCalculator.evaluate("-7 2 /"));
        assertEquals("-3", RpnCalculator.evaluate("7 -2 /"));
        assertEquals("3", RpnCalculator.evaluate("-7 -2 /"));
    }

    @Test
    void longExpression() {
        assertEquals("14", RpnCalculator.evaluate("5 1 2 + 4 * + 3 -"));
        assertEquals("-5", RpnCalculator.evaluate("2 3 4 * 5 - -"));
    }

    @Test
    void largeLongNumbers() {
        assertEquals("9223372036854775807", RpnCalculator.evaluate("9223372036854775806 1 +"));
        assertEquals("-9223372036854775808", RpnCalculator.evaluate("-9223372036854775808"));
    }

    @Test
    void extraSpacesAreIgnored() {
        assertEquals("7", RpnCalculator.evaluate("   3   4   +   "));
    }

    @Test
    void emptyExpressionIsError() {
        assertEquals("ERROR", RpnCalculator.evaluate(""));
        assertEquals("ERROR", RpnCalculator.evaluate("    "));
        assertEquals("ERROR", RpnCalculator.evaluate(null));
    }

    @Test
    void divisionByZeroIsError() {
        assertEquals("ERROR", RpnCalculator.evaluate("1 0 /"));
        assertEquals("ERROR", RpnCalculator.evaluate("5 3 3 - /"));
    }

    @Test
    void missingOperandsIsError() {
        assertEquals("ERROR", RpnCalculator.evaluate("+"));
        assertEquals("ERROR", RpnCalculator.evaluate("1 +"));
        assertEquals("ERROR", RpnCalculator.evaluate("1 2 + *"));
    }

    @Test
    void extraOperandsIsError() {
        assertEquals("ERROR", RpnCalculator.evaluate("1 2"));
        assertEquals("ERROR", RpnCalculator.evaluate("1 2 3 +"));
    }

    @Test
    void wrongTokensIsError() {
        assertEquals("ERROR", RpnCalculator.evaluate("abc"));
        assertEquals("ERROR", RpnCalculator.evaluate("1 2 ^"));
        assertEquals("ERROR", RpnCalculator.evaluate("1.5 2 +"));
        assertEquals("ERROR", RpnCalculator.evaluate("1 2 ++"));
        assertEquals("ERROR", RpnCalculator.evaluate("9223372036854775808 1 +"));
    }
}
