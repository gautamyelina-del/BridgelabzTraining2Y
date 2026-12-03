import java.util.Locale;

public class Title {
    private final String title;
    private Title next;

    public Title(String title) {
        this.title = title;
    }

    public static int searchByKeyword(Title head, String keyword) {
        if (keyword == null) {
            throw new IllegalArgumentException("Keyword cannot be null");
        }
        return searchRecursive(head, keyword.toLowerCase(Locale.ROOT));
    }

    private static int searchRecursive(Title current, String keyword) {
        if (current == null) {
            return 0;
        }

        int matches = 0;
        if (current.title.toLowerCase(Locale.ROOT).contains(keyword)) {
            System.out.println("Matching book: " + current.title);
            matches = 1;
        }
        return matches + searchRecursive(current.next, keyword);
    }

    public static void main(String[] args) {
        Title head = new Title("Java Basics");
        head.next = new Title("Data Structures");
        head.next.next = new Title("ADVANCED JAVA");

        int matches = searchByKeyword(head, "java");
        System.out.println("Total matches: " + matches);
    }
}
