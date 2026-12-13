package lab7;

public class RingDeque {

    public static final int DEFAULT_CAPACITY = 500;

    private final String[] items;
    private int head;
    private int size;

    public RingDeque() {
        this(DEFAULT_CAPACITY);
    }

    public RingDeque(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Ёмкость должна быть больше нуля");
        }
        items = new String[capacity];
    }

    public void addFirst(String word) {
        checkWord(word);
        checkNotFull();
        head = (head - 1 + items.length) % items.length;
        items[head] = word;
        size++;
    }

    public void addLast(String word) {
        checkWord(word);
        checkNotFull();
        int tail = (head + size) % items.length;
        items[tail] = word;
        size++;
    }

    public String removeFirst() {
        checkNotEmpty();
        String word = items[head];
        items[head] = null;
        head = (head + 1) % items.length;
        size--;
        return word;
    }

    public String removeLast() {
        checkNotEmpty();
        int lastIndex = (head + size - 1) % items.length;
        String word = items[lastIndex];
        items[lastIndex] = null;
        size--;
        return word;
    }

    public String first() {
        checkNotEmpty();
        return items[head];
    }

    public String last() {
        checkNotEmpty();
        return items[(head + size - 1) % items.length];
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == items.length;
    }

    private void checkNotEmpty() {
        if (isEmpty()) {
            throw new IllegalStateException("Дек пуст");
        }
    }

    private void checkNotFull() {
        if (isFull()) {
            throw new IllegalStateException("Дек переполнен");
        }
    }

    private static void checkWord(String word) {
        if (word == null || word.isEmpty()) {
            throw new IllegalArgumentException("Слово не может быть пустым");
        }
        for (int i = 0; i < word.length(); i++) {
            if (Character.isWhitespace(word.charAt(i))) {
                throw new IllegalArgumentException("В слове нельзя использовать пробелы");
            }
        }
    }
}
