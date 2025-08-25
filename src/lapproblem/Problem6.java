package lapproblem;

public class Problem6 {
    public static void main(String[] args) {
        int n = 10000;

        long start = System.nanoTime();
        String s = "";
        for (int i = 0; i < n; i++) s += i;
        long end = System.nanoTime();
        System.out.println("String: " + (end - start));

        start = System.nanoTime();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) sb.append(i);
        end = System.nanoTime();
        System.out.println("StringBuilder: " + (end - start));

        start = System.nanoTime();
        StringBuffer sbf = new StringBuffer();
        for (int i = 0; i < n; i++) sbf.append(i);
        end = System.nanoTime();
        System.out.println("StringBuffer: " + (end - start));
    }
}
