import java.util.Scanner;

public class TextCompressor {
    public static int getLength(String s) {
        int count = 0;
        try {
            while (true) {
                s.charAt(count);
                count++;
            }
        } catch (Exception e) {}
        return count;
    }

    public static String compress(String s) {
        StringBuilder result = new StringBuilder();
        int len = getLength(s);
        for (int i = 0; i < len; ) {
            char c = s.charAt(i);
            int count = 1;
            while (i + count < len && s.charAt(i + count) == c) {
                count++;
            }
            result.append(c).append(count);
            i += count;
        }
        return result.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        sc.close();

        String compressed = compress(text);
        System.out.println("Original: " + text);
        System.out.println("Compressed: " + compressed);
    }
}
