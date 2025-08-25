package lapproblem;
import java.util.*;

public class Problem1 {
    static int[] findOccurrences(String text, String find) {
        int[] pos = new int[text.length()];
        int count = 0, index = text.indexOf(find);
        while (index != -1) {
            pos[count++] = index;
            index = text.indexOf(find, index + 1);
        }
        return Arrays.copyOf(pos, count);
    }

    static String manualReplace(String text, String find, String repl) {
        StringBuilder sb = new StringBuilder();
        int[] occ = findOccurrences(text, find);
        int last = 0;
        for (int i = 0; i < occ.length; i++) {
            sb.append(text.substring(last, occ[i]));
            sb.append(repl);
            last = occ[i] + find.length();
        }
        sb.append(text.substring(last));
        return sb.toString();
    }

    static boolean compare(String text, String find, String repl) {
        return text.replace(find, repl).equals(manualReplace(text, find, repl));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        String find = sc.nextLine();
        String repl = sc.nextLine();
        System.out.println(manualReplace(text, find, repl));
        System.out.println(compare(text, find, repl));
    }
}
