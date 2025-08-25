public class StringBuiltInMethods {
    public static void main(String[] args) {
        String sampleText = " Java Programming is Fun and Challenging! ";
        System.out.println("Original length (with spaces): " + sampleText.length());
        String trimmedText = sampleText.trim();
        System.out.println("Trimmed length (no leading/trailing spaces): " + trimmedText.length());
        System.out.println("Character at index 5: " + sampleText.charAt(5));
        String subText = trimmedText.substring(5, 16);
        System.out.println("Substring extracted: " + subText);
        int funIndex = trimmedText.indexOf("Fun");
        System.out.println("Index of 'Fun': " + funIndex);
        System.out.println("Contains 'Java': " + trimmedText.contains("Java"));
        System.out.println("Starts with 'Java': " + trimmedText.startsWith("Java"));
        System.out.println("Ends with '!': " + trimmedText.endsWith("!"));
        System.out.println("Uppercase: " + trimmedText.toUpperCase());
        System.out.println("Lowercase: " + trimmedText.toLowerCase());
        System.out.println("Number of vowels: " + countVowels(trimmedText));
        System.out.print("Occurrences of 'a': ");
        findAllOccurrences(trimmedText, 'a');
    }

    public static int countVowels(String text) {
        int count = 0;
        text = text.toLowerCase();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }
        }
        return count;
    }

    public static void findAllOccurrences(String text, char target) {
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == target) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }
}
