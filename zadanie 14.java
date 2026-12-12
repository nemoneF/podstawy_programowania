// zadanie14  https://www.codewars.com/kata/529eef7a9194e0cbc1000255/train/java

import java.util.Arrays;

public class Kata {
  public static boolean isAnagram(String a, String b) {
    if (a.length() != b.length()) {
      return false;
    }

    char[] charsA = a.toLowerCase().toCharArray();
    char[] charsB = b.toLowerCase().toCharArray();

    Arrays.sort(charsA);
    Arrays.sort(charsB);

    return Arrays.equals(charsA, charsB);
  }
}
