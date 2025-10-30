import java.util.Scanner;

public class removeVowels {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        String str = sc.nextLine();
        String result = str.replaceAll("(?i)[aeiou]", "");
        System.out.println("Without vowels: " + result);
        sc.close();
    }
}
