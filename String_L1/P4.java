public class P4 {
    public static void generateException() {

        String text = null;

        System.out.println(text.length());
    }

    public static void handleException() {

        String text = null;

        try {
            System.out.println(text.length());
        }
        catch (NullPointerException e) {
            System.out.println("NullPointerException handled!");
            System.out.println("String is null.");
        }
    }

    public static void main(String[] args) {

        System.out.println("Handling NullPointerException:");

        handleException();

        System.out.println("\nProgram completed.");
    }
}
