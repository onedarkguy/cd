
import java.util.Collections;
import java.util.LinkedList;
import java.util.Scanner;

public class LinkedListExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<String> items = new LinkedList<>();

        items.add("Pen");
        items.add("Notebook");
        items.add("Pencil");

        int choice;
        do {
            System.out.println("\n--- MENU (LinkedList of Items) ---");
            System.out.println("1. Insert item (beginning/end/position)");
            System.out.println("2. Remove item (beginning/end/position)");
            System.out.println("3. Display items in ascending order");
            System.out.println("4. Display items in descending order");
            System.out.println("5. Display a particular item (by index)");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter item name: ");
                    String item = sc.nextLine();
                    System.out.print("Insert at (1=beginning, 2=end, 3=position): ");
                    int pos = sc.nextInt();
                    if (pos == 1)
                        items.addFirst(item);
                    else if (pos == 2)
                        items.addLast(item);
                    else {
                        System.out.print("Enter index: ");
                        int idx = sc.nextInt();
                        if (idx >= 0 && idx <= items.size())
                            items.add(idx, item);
                        else
                            System.out.println("Invalid index!");
                    }
                    break;
                case 2:
                    System.out.print("Remove from (1=beginning, 2=end, 3=position): ");
                    int rem = sc.nextInt();
                    if (rem == 1 && !items.isEmpty())
                        items.removeFirst();
                    else if (rem == 2 && !items.isEmpty())
                        items.removeLast();
                    else if (rem == 3) {
                        System.out.print("Enter index: ");
                        int idx = sc.nextInt();
                        if (idx >= 0 && idx < items.size())
                            items.remove(idx);
                        else
                            System.out.println("Invalid index!");
                    }
                    break;
                case 3:
                    LinkedList<String> asc = new LinkedList<>(items);
                    Collections.sort(asc);
                    System.out.println("Ascending: " + asc);
                    break;
                case 4:
                    LinkedList<String> desc = new LinkedList<>(items);
                    Collections.sort(desc, Collections.reverseOrder());
                    System.out.println("Descending: " + desc);
                    break;
                case 5:
                    System.out.print("Enter index: ");
                    int index = sc.nextInt();
                    if (index >= 0 && index < items.size())
                        System.out.println("Item at index " + index + ": " + items.get(index));
                    else
                        System.out.println("Invalid index!");
                    break;
                case 6:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 6);

        sc.close();
    }
}
