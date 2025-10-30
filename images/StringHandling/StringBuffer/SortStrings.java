import java.util.Arrays;
import java.util.Scanner;

public class SortStrings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] arr = new String[4];
        System.out.println("Enter 4 strings:");
        for (int i = 0; i < 4; i++) {
            arr[i] = sc.nextLine();
        }

        Arrays.sort(arr);
        System.out.println("Sorted strings: " + Arrays.toString(arr));
        sc.close();
    }
}
