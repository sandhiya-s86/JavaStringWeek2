import java.util.Scanner;

public class SpellChecker {
    public static String[] splitSentence(String sentence) {
        int count = 0;
        for (int i = 0; i < sentence.length(); i++) {
            if (sentence.charAt(i) == ' ' || sentence.charAt(i) == '.' || sentence.charAt(i) == ',')
                count++;
        }
        String[] words = new String[count + 1];
        int start = 0, index = 0;
        for (int i = 0; i < sentence.length(); i++) {
            if (sentence.charAt(i) == ' ' || sentence.charAt(i) == '.' || sentence.charAt(i) == ',') {
                words[index++] = sentence.substring(start, i);
                start = i + 1;
            }
        }
        words[index] = sentence.substring(start);
        return words;
    }

    public static int stringDistance(String a, String b) {
        int lenA = a.length(), lenB = b.length(), dist = 0;
        if (lenA == lenB) {
            for (int i = 0; i < lenA; i++)
                if (a.charAt(i) != b.charAt(i)) dist++;
        } else dist = Math.abs(lenA - lenB);
        return dist;
    }

    public static String findClosest(String word, String[] dictionary) {
        int minDist = Integer.MAX_VALUE;
        String suggestion = word;
        for (String dictWord : dictionary) {
            int dist = stringDistance(word, dictWord);
            if (dist < minDist) {
                minDist = dist;
                suggestion = dictWord;
            }
        }
        return (minDist <= 2) ? suggestion : word;
    }

    public static void displayResults(String[] words, String[] dictionary) {
        System.out.printf("%-15s %-15s %-10s %-10s\n", "Word", "Suggestion", "Distance", "Status");
        for (String word : words) {
            String suggestion = findClosest(word, dictionary);
            int dist = stringDistance(word, suggestion);
            String status = (dist == 0) ? "Correct" : "Misspelled";
            System.out.printf("%-15s %-15s %-10d %-10s\n", word, suggestion, dist, status);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] dictionary = {"apple", "banana", "grape", "orange", "mango", "pear"};
        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();
        String[] words = splitSentence(sentence);
        displayResults(words, dictionary);
        sc.close();
    }
}
