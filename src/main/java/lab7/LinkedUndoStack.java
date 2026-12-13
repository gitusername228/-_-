package lab7;

public class LinkedUndoStack {

    private static class Node {
        private final String value;
        private final Node next;

        private Node(String value, Node next) {
            this.value = value;
            this.next = next;
        }
    }

    private Node head;
    private int size;

    public void push(String command) {
        if (!isValid(command)) {
            throw new IllegalArgumentException("Команда должна быть непустой строкой без пробелов");
        }
        head = new Node(command, head);
        size++;
    }

    public String pop() {
        if (head == null) {
            throw new IllegalStateException("Стек пуст");
        }
        String value = head.value;
        head = head.next;
        size--;
        return value;
    }

    public String top() {
        if (head == null) {
            throw new IllegalStateException("Стек пуст");
        }
        return head.value;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return head == null;
    }

    private static boolean isValid(String command) {
        if (command == null || command.isEmpty()) {
            return false;
        }
        for (int i = 0; i < command.length(); i++) {
            if (Character.isWhitespace(command.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}
