package lab7;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class DequeCliTest {

    private String run(DequeCli cli, String... lines) {
        String input = String.join("\n", lines) + "\n";
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(buffer);
        cli.run(new Scanner(input), out);
        out.flush();
        return buffer.toString().replace("\r\n", "\n");
    }

    private String run(String... lines) {
        return run(new DequeCli(), lines);
    }

    @Test
    void insertionsPrintNothing() {
        assertEquals("", run("ADD_FIRST a", "ADD_LAST b", "EXIT"));
    }

    @Test
    void firstLastAndSizeWork() {
        String result = run("ADD_LAST a", "ADD_LAST b", "ADD_FIRST c", "FIRST", "LAST", "SIZE", "EXIT");
        assertEquals("c\nb\n3\n", result);
    }

    @Test
    void removeCommandsPrintWords() {
        String result = run("ADD_LAST a", "ADD_LAST b", "ADD_LAST c",
                "REMOVE_FIRST", "REMOVE_LAST", "SIZE", "EXIT");
        assertEquals("a\nc\n1\n", result);
    }

    @Test
    void emptyPrintsYesOrNo() {
        String result = run("EMPTY", "ADD_LAST a", "EMPTY", "REMOVE_LAST", "EMPTY", "EXIT");
        assertEquals("YES\nNO\na\nYES\n", result);
    }

    @Test
    void commandsAreCaseInsensitiveAndSpacesAtEdgesAreIgnored() {
        String result = run("  add_first   Word  ", "  Size ", "eMpTy", "  last  ", "EXIT");
        assertEquals("1\nNO\nWord\n", result);
    }

    @Test
    void wordKeepsItsCase() {
        assertEquals("Hello\n", run("ADD_LAST Hello", "FIRST", "EXIT"));
    }

    @Test
    void unknownCommandIsError() {
        assertEquals("ERROR\nERROR\n", run("JUMP", "", "EXIT"));
    }

    @Test
    void wrongNumberOfArgumentsIsError() {
        String result = run("ADD_FIRST", "ADD_LAST a b", "SIZE 5", "REMOVE_FIRST x", "FIRST 1", "EMPTY now", "SIZE", "EXIT");
        assertEquals("ERROR\nERROR\nERROR\nERROR\nERROR\nERROR\n0\n", result);
    }

    @Test
    void readingAndRemovingFromEmptyDequeIsError() {
        String result = run("REMOVE_FIRST", "REMOVE_LAST", "FIRST", "LAST", "SIZE", "EXIT");
        assertEquals("ERROR\nERROR\nERROR\nERROR\n0\n", result);
    }

    @Test
    void overflowIsErrorAndDequeStaysTheSame() {
        String result = run(new DequeCli(2), "ADD_LAST a", "ADD_LAST b", "ADD_LAST c",
                "ADD_FIRST d", "SIZE", "FIRST", "LAST", "EXIT");
        assertEquals("ERROR\nERROR\n2\na\nb\n", result);
    }

    @Test
    void defaultCapacityIs500() {
        String[] lines = new String[503];
        for (int i = 0; i < 501; i++) {
            lines[i] = "ADD_LAST w" + i;
        }
        lines[501] = "SIZE";
        lines[502] = "EXIT";
        assertEquals("ERROR\n500\n", run(lines));
    }

    @Test
    void dequeWorksAroundTheEndOfTheArray() {
        String result = run(new DequeCli(3), "ADD_LAST a", "ADD_LAST b", "ADD_LAST c",
                "REMOVE_FIRST", "ADD_LAST d", "ADD_FIRST e", "FIRST", "LAST", "SIZE", "EXIT");
        assertEquals("a\nERROR\nb\nd\n3\n", result);
    }

    @Test
    void readingStopsAtExit() {
        assertEquals("0\n", run("SIZE", "EXIT", "SIZE"));
    }

    @Test
    void readingStopsAtEndOfInputWithoutExit() {
        assertEquals("0\n", run("SIZE"));
    }

    @Test
    void exitIsCaseInsensitive() {
        assertEquals("0\n", run("SIZE", "  exit ", "SIZE"));
    }
}
