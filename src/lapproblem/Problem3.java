package lapproblem;
import java.util.*;

public class Problem3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine().toLowerCase();
        int v = 0, c = 0, d = 0, sp = 0;
        for (char ch : s.toCharArray()) {
            if ("aeiou".indexOf(ch) != -1) v++;
            else if (ch >= 'a' && ch <= 'z') c++;
            else if (Character.isDigit(ch)) d++;
            else sp++;
        }
        System.out.println(v + " " + c + " " + d + " " + sp);
    }
}

