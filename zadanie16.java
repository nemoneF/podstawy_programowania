//https://www.codewars.com/kata/59a96d71dbe3b06c0200009c/train/java
public class Kata {
    public static String generateShape(int n) {
        if (n < 1 || n > 50) {
            throw new IllegalArgumentException("n must be between 1 and 50");
        }

        String row = "+".repeat(n);
        StringBuilder sb = new StringBuilder(n * (n + 1));

        for (int i = 0; i < n; i++) {
            sb.append(row);
            if (i < n - 1) {
                sb.append('\n');
            }
        }

        return sb.toString();
    }
}
