import java.util.Scanner;
public class P2 {
    
    public static int findLength(String text) {

        int count = 0;

        try {
            while (true) {
                text.charAt(count);
                count++;
            }
        } 
        catch (StringIndexOutOfBoundsException e) {
        }

        return count;
    }

    public static String[] splitUsingCharAt(String text) {

        int length = findLength(text);

        int wordCount = 0;
        boolean insideWord = false;

        for (int i = 0; i < length; i++) {
            char ch = text.charAt(i);
            if (ch != ' ' && !insideWord) {
                wordCount++;
                insideWord = true;
            }
            if (ch == ' ') {
                insideWord = false;
            }
        }

        String[] words = new String[wordCount];

        int wordIndex = 0;
        String word = "";

        for (int i = 0; i < length; i++) {
            char ch = text.charAt(i);
            if (ch != ' ') {
                word = word + ch;
            }else if (!word.equals("")) {
                words[wordIndex] = word;
                wordIndex++;
                word = "";
            }
        }

        if (!word.equals("")) {
            words[wordIndex] = word;
        }

        return words;
    }

    public static boolean compareArrays(String[] arr1, String[] arr2) {

        if (arr1.length != arr2.length) {
            return false;
        }

        for (int i = 0; i < arr1.length; i++) {
            if (!arr1[i].equals(arr2[i])) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String text = sc.nextLine();

        String[] userDefinedWords = splitUsingCharAt(text);

        String[] builtInWords = text.split(" ");

        System.out.println("\nWords using charAt():");

        for (int i = 0; i < userDefinedWords.length; i++) {
            System.out.println(userDefinedWords[i]);
        }

        System.out.println("\nWords using split():");

        for (int i = 0; i < builtInWords.length; i++) {
            System.out.println(builtInWords[i]);
        }

        boolean result = compareArrays(userDefinedWords, builtInWords);

        System.out.println("\nAre both results same? " + result);
    }
}