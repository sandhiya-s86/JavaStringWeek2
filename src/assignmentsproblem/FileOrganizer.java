import java.util.Scanner;

public class FileOrganizer {
    public static String getExtension(String filename) {
        int dot = filename.lastIndexOf('.');
        if (dot == -1) return "No Extension";
        return filename.substring(dot + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String filename = sc.nextLine();
        sc.close();

        String ext = getExtension(filename);
        System.out.println("File: " + filename);
        System.out.println("Extension: " + ext);
    }
}
