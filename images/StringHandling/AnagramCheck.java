import java.util.*;

public class AnagramCheck {
    public static boolean isAnagram(String s1, String s2) {
        char[] a = s1.toLowerCase().replaceAll("\\s", "").toCharArray();
        char[] b = s2.toLowerCase().replaceAll("\\s", "").toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        return Arrays.equals(a, b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first string: ");
        String s1 = sc.nextLine();
        System.out.print("Enter second string: ");
        String s2 = sc.nextLine();
        System.out.println("Anagram? " + isAnagram(s1, s2));
        sc.close();
    }
}
