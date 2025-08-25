public class StringPerformanceComparison {
    public static void main(String[] args) {
        System.out.println("=== PERFORMANCE COMPARISON ===");

        long startTime = System.nanoTime();
        String result1 = concatenateWithString(10000);
        long endTime = System.nanoTime();
        System.out.println("String concatenation time: " + (endTime - startTime) + " ns");

        startTime = System.nanoTime();
        String result2 = concatenateWithStringBuilder(10000);
        endTime = System.nanoTime();
        System.out.println("StringBuilder concatenation time: " + (endTime - startTime) + " ns");

        startTime = System.nanoTime();
        String result3 = concatenateWithStringBuffer(10000);
        endTime = System.nanoTime();
        System.out.println("StringBuffer concatenation time: " + (endTime - startTime) + " ns");

        System.out.println("\n=== StringBuilder Methods Demo ===");
        demonstrateStringBuilderMethods();

        System.out.println("\n=== Thread Safety Demo ===");
        demonstrateThreadSafety();

        System.out.println("\n=== String Comparison Methods ===");
        compareStringComparisonMethods();

        System.out.println("\n=== Memory Efficiency Demo ===");
        demonstrateMemoryEfficiency();
    }

    public static String concatenateWithString(int iterations) {
        String result = "";
        for (int i = 0; i < iterations; i++) {
            result += "Java " + i + " ";
        }
        return result;
    }

    public static String concatenateWithStringBuilder(int iterations) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < iterations; i++) {
            sb.append("Java ").append(i).append(" ");
        }
        return sb.toString();
    }

    public static String concatenateWithStringBuffer(int iterations) {
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < iterations; i++) {
            sb.append("Java ").append(i).append(" ");
        }
        return sb.toString();
    }

    public static void demonstrateStringBuilderMethods() {
        StringBuilder sb = new StringBuilder("Hello World");
        System.out.println("Original: " + sb);
        sb.append(" Java");
        System.out.println("After append: " + sb);
        sb.insert(6, "Beautiful ");
        System.out.println("After insert: " + sb);
        sb.delete(6, 16);
        System.out.println("After delete: " + sb);
        sb.deleteCharAt(5);
        System.out.println("After deleteCharAt: " + sb);
        sb.reverse();
        System.out.println("After reverse: " + sb);
        sb.reverse();
        sb.replace(0, 5, "Hi");
        System.out.println("After replace: " + sb);
        sb.setCharAt(0, 'Y');
        System.out.println("After setCharAt: " + sb);
        System.out.println("Capacity: " + sb.capacity());
        sb.ensureCapacity(100);
        System.out.println("After ensureCapacity(100): " + sb.capacity());
        sb.trimToSize();
        System.out.println("After trimToSize(), capacity: " + sb.capacity());
    }

    public static void demonstrateThreadSafety() {
        StringBuffer sb = new StringBuffer("Start");
        Runnable task = () -> {
            for (int i = 0; i < 5; i++) {
                sb.append("X");
            }
        };
        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("StringBuffer final result (thread-safe): " + sb);

        StringBuilder unsafeSb = new StringBuilder("Start");
        Runnable unsafeTask = () -> {
            for (int i = 0; i < 5; i++) {
                unsafeSb.append("X");
            }
        };
        Thread u1 = new Thread(unsafeTask);
        Thread u2 = new Thread(unsafeTask);
        u1.start();
        u2.start();
        try {
            u1.join();
            u2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("StringBuilder final result (not thread-safe, may differ): " + unsafeSb);
    }

    public static void compareStringComparisonMethods() {
        String str1 = "Hello";
        String str2 = "Hello";
        String str3 = new String("Hello");
        System.out.println("Using == : " + (str1 == str2));
        System.out.println("Using == with new String: " + (str1 == str3));
        System.out.println("Using equals(): " + str1.equals(str3));
        System.out.println("Using equalsIgnoreCase(): " + str1.equalsIgnoreCase("hello"));
        System.out.println("Using compareTo(): " + str1.compareTo(str3));
        System.out.println("Using compareToIgnoreCase(): " + str1.compareToIgnoreCase("hello"));
    }

    public static void demonstrateMemoryEfficiency() {
        String s1 = "Hello";
        String s2 = "Hello";
        String s3 = new String("Hello");
        System.out.println("s1 == s2 (string pool): " + (s1 == s2));
        System.out.println("s1 == s3 (new object): " + (s1 == s3));
        StringBuilder sb = new StringBuilder();
        System.out.println("Initial capacity of StringBuilder: " + sb.capacity());
        sb.append("This is a test string for capacity demo.");
        System.out.println("Capacity after append: " + sb.capacity());
    }
}
