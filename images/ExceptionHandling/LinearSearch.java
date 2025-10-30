
import java.util.InputMismatchException;
import java.util.Scanner;

public class LinearSearch {

    public static int linearSearch(int[] arr, int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Enter the size of the array: ");
            int size = scanner.nextInt();

            if (size <= 0) {
                System.out.println("Array size must be positive.");
                return;
            }

            int[] arr = new int[size];

            System.out.println("Enter " + size + " elements:");
            for (int i = 0; i < size; i++) {
                arr[i] = scanner.nextInt();
            }

            System.out.print("Enter the element to search: ");
            int key = scanner.nextInt();

            int resultIndex = linearSearch(arr, key);

            if (resultIndex != -1) {
                System.out.println("Element " + key + " found at index: " + resultIndex);
            } else {
                System.out.println("Element " + key + " not found in the array.");
            }
        } catch (InputMismatchException ime) {
            System.out.println("Error: Please enter valid integer input.");
        } catch (ArrayIndexOutOfBoundsException aioobe) {
            System.out.println("Error: Array index is out of bounds.");
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
