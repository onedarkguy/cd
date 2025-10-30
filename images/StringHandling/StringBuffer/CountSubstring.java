import java.util.Scanner;

public class CountSubstring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter main string: ");
        StringBuffer sb = new StringBuffer(sc.nextLine());
        System.out.print("Enter substring to count: ");
        String sub = sc.nextLine();

        String str = sb.toString();
        int count = 0, index = 0;
        while ((index = str.indexOf(sub, index)) != -1) {
            count++;
            index += sub.length();
        }

        System.out.println("Occurrences of \"" + sub + "\": " + count);
        sc.close();
    }
}
