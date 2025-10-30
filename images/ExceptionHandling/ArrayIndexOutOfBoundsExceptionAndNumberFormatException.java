
public class ArrayIndexOutOfBoundsExceptionAndNumberFormatException {

    public static void main(String[] args) {
        // Array for demonstration
        int[] numbers = {10, 20, 30};

        try {
            // Accessing invalid index to cause ArrayIndexOutOfBoundsException
            System.out.println("Accessing index 5: " + numbers[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught ArrayIndexOutOfBoundsException: " + e.getMessage());
        }

        try {
            // Trying to convert invalid string to integer to cause NumberFormatException
            String invalidNumber = "abc123";
            int num = Integer.parseInt(invalidNumber);
            System.out.println("Parsed number: " + num);
        } catch (NumberFormatException e) {
            System.out.println("Caught NumberFormatException: " + e.getMessage());
        }

        System.out.println("Program continues after exception handling.");
    }
}
