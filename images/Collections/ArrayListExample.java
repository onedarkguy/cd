
import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> marks = new ArrayList<>();

        marks.add(78);
        marks.add(85);
        marks.add(92);
        marks.add(67);

        int choice;
        do {
            System.out.println("\n--- MENU (ArrayList of Student Marks) ---");
            System.out.println("1. Display total number of students");
            System.out.println("2. Display marks of a particular student (by index)");
            System.out.println("3. Display marks of all students");
            System.out.println("4. Delete marks of a particular student (by index)");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Total students: " + marks.size());
                    break;
                case 2:
                    System.out.print("Enter index (starting from 0): ");
                    int index = sc.nextInt();
                    if (index >= 0 && index < marks.size()) {
                        System.out.println("Marks of student at index " + index + ": " + marks.get(index));
                    } else {
                        System.out.println("Invalid index!");
                    }
                    break;
                case 3:
                    System.out.println("All students' marks: " + marks);
                    break;
                case 4:
                    System.out.print("Enter index to delete: ");
                    int delIndex = sc.nextInt();
                    if (delIndex >= 0 && delIndex < marks.size()) {
                        System.out.println("Removed: " + marks.remove(delIndex));
                    } else {
                        System.out.println("Invalid index!");
                    }
                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);

        sc.close();
    }
}
