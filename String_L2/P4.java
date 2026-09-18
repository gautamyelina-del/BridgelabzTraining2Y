import java.util.Scanner;
public class P4 {
    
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

        int index = 0;
        String word = "";

        for (int i = 0; i < length; i++) {
            char ch = text.charAt(i);
            if (ch != ' ') {
                word = word + ch;
            }else if (!word.equals("")) {
                words[index] = word;
                index++;
                word = "";
            }
        }

        if (!word.equals("")) {
            words[index] = word;
        }

        return words;
    }

    public static String[][] create2DArray(String[] words) {

        String[][] result = new String[words.length][2];

        for (int i = 0; i < words.length; i++) {
            result[i][0] = words[i];
            int length = findLength(words[i]);
            result[i][1] = String.valueOf(length);
        }

        return result;
    }

    public static int[] findShortestLongest(String[][] data) {

        int shortest = 0;
        int longest = 0;

        for (int i = 1; i < data.length; i++) {
            int currentLength = Integer.parseInt(data[i][1]);
            int shortestLength = Integer.parseInt(data[shortest][1]);
            int longestLength = Integer.parseInt(data[longest][1]);
            if (currentLength < shortestLength) {
                shortest = i;
            }
            if (currentLength > longestLength) {
                longest = i;
            }
        }

        return new int[]{shortest, longest};
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String text = sc.nextLine();

        String[] words = splitUsingCharAt(text);

        String[][] data = create2DArray(words);

        int[] result = findShortestLongest(data);

        int shortestIndex = result[0];
        int longestIndex = result[1];

        System.out.println("\nShortest String: "
                + data[shortestIndex][0]);

        System.out.println("Length: "
                + Integer.parseInt(data[shortestIndex][1]));

        System.out.println("\nLongest String: "
                + data[longestIndex][0]);

        System.out.println("Length: "
                + Integer.parseInt(data[longestIndex][1]));
    }
}