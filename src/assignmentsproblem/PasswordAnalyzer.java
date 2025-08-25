import java.util.Scanner;

public class PasswordAnalyzer {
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

    public static boolean hasUpperCase(String s) {
        for (int i = 0; i < getLength(s); i++) {
            if (Character.isUpperCase(s.charAt(i))) return true;
        }
        return false;
    }

    public static boolean hasLowerCase(String s) {
        for (int i = 0; i < getLength(s); i++) {
            if (Character.isLowerCase(s.charAt(i))) return true;
        }
        return false;
    }

    public static boolean hasDigit(String s) {
        for (int i = 0; i < getLength(s); i++) {
            if (Character.isDigit(s.charAt(i))) return true;
        }
        return false;
    }

    public static boolean hasSpecialChar(String s) {
        String specials = "!@#$%^&*()-_=+[]{}|;:'\",.<>?/`~";
        for (int i = 0; i < getLength(s); i++) {
            if (specials.indexOf(s.charAt(i)) != -1) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String password = sc.nextLine();
        sc.close();

        int length = getLength(password);
        boolean upper = hasUpperCase(password);
        boolean lower = hasLowerCase(password);
        boolean digit = hasDigit(password);
        boolean special = hasSpecialChar(password);

        int score = 0;
        if (length >= 8) score++;
        if (upper) score++;
        if (lower) score++;
        if (digit) score++;
        if (special) score++;

        System.out.println("Password: " + password);
        System.out.println("Length: " + length);
        System.out.println("Has Uppercase: " + upper);
        System.out.println("Has Lowercase: " + lower);
        System.out.println("Has Digit: " + digit);
        System.out.println("Has Special Char: " + special);

        if (score == 5) System.out.println("Strength: Strong");
        else if (score >= 3) System.out.println("Strength: Medium");
        else System.out.println("Strength: Weak");
    }
}
