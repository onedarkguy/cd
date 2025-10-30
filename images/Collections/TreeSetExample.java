
import java.util.*;

public class TreeSetExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TreeSet<Integer> scores = new TreeSet<>();

        int choice;
        do {
            System.out.println("\n--- MENU (TreeSet of Scores) ---");
            System.out.println("1. ADD_SCORE");
            System.out.println("2. REMOVE_SCORE");
            System.out.println("3. HIGHEST_SCORE");
            System.out.println("4. LOWEST_SCORE");
            System.out.println("5. COUNT_RANGE");
            System.out.println("6. NEXT_SCORE");
            System.out.println("7. PREV_SCORE");
            System.out.println("8. PRINT_SCORES");
            System.out.println("9. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter score: ");
                    scores.add(sc.nextInt());
                    break;
                case 2:
                    System.out.print("Enter score to remove: ");
                    int s = sc.nextInt();
                    if (scores.remove(s))
                        System.out.println("Removed " + s);
                    else
                        System.out.println("Score not found.");
                    break;
                case 3:
                    if (scores.isEmpty())
                        System.out.println("NO SCORES");
                    else
                        System.out.println("Highest: " + scores.last());
                    break;
                case 4:
                    if (scores.isEmpty())
                        System.out.println("NO SCORES");
                    else
                        System.out.println("Lowest: " + scores.first());
                    break;
                case 5:
                    System.out.print("Enter lower bound: ");
                    int low = sc.nextInt();
                    System.out.print("Enter upper bound: ");
                    int high = sc.nextInt();
                    System.out.println("Count in range: " + scores.subSet(low, true, high, true).size());
                    break;
                case 6:
                    System.out.print("Enter score: ");
                    int next = sc.nextInt();
                    Integer ns = scores.ceiling(next);
                    System.out.println(ns == null ? "NO NEXT SCORE" : "Next Score: " + ns);
                    break;
                case 7:
                    System.out.print("Enter score: ");
                    int prev = sc.nextInt();
                    Integer ps = scores.floor(prev);
                    System.out.println(ps == null ? "NO PREV SCORE" : "Prev Score: " + ps);
                    break;
                case 8:
                    if (scores.isEmpty())
                        System.out.println("NO SCORES");
                    else {
                        System.out.println("Scores (Descending): " + scores.descendingSet());
                    }
                    break;
                case 9:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 9);

        sc.close();
    }
}
