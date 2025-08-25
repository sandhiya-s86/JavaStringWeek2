import java.util.Scanner;

public class CSVAnalyzer {
    public static String[] splitCSV(String line) {
        int commas = 0;
        for (int i = 0; i < line.length(); i++) if (line.charAt(i) == ',') commas++;
        String[] parts = new String[commas + 1];
        int start = 0, idx = 0;
        for (int i = 0; i < line.length(); i++) {
            if (line.charAt(i) == ',') {
                parts[idx++] = line.substring(start, i).trim();
                start = i + 1;
            }
        }
        parts[idx] = line.substring(start).trim();
        return parts;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();
        sc.close();

        String[] fields = splitCSV(line);
        System.out.println("Number of fields: " + fields.length);
        for (int i = 0; i < fields.length; i++) {
            System.out.println("Field " + (i + 1) + ": " + fields[i]);
        }
    }
}
