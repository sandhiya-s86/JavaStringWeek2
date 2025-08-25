import java.util.Scanner;

public class TextCalculator {
    public static int toNumber(String word) {
        word = word.toLowerCase();
        switch (word) {
            case "zero": return 0;
            case "one": return 1;
            case "two": return 2;
            case "three": return 3;
            case "four": return 4;
            case "five": return 5;
            case "six": return 6;
            case "seven": return 7;
            case "eight": return 8;
            case "nine": return 9;
            default: return -1;
        }
    }

    public static int calculate(String expr) {
        String[] parts = expr.split(" ");
        if (parts.length != 3) return Integer.MIN_VALUE;

        int num1 = toNumber(parts[0]);
        int num2 = toNumber(parts[2]);
        String op = parts[1];

        if (num1 == -1 || num2 == -1) return Integer.MIN_VALUE;

        switch (op) {
            case "plus": return num1 + num2;
            case "minus": return num1 - num2;
            case "times": return num1 * num2;
            case "divided": return num2 != 0 ? num1 / num2 : Integer.MIN_VALUE;
            default: return Integer.MIN_VALUE;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String expression = sc.nextLine();
        sc.close();

        int result = calculate(expression);
        if (result == Integer.MIN_VALUE) {
            System.out.println("Invalid expression");
        } else {
            System.out.println("Result: " + result);
        }
    }
}
