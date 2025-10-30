
import java.util.*;

class SetExample {

    public static Set<Integer> arrayToSet(int[] arr) {
        Set<Integer> set = new HashSet<>();
        for (int num : arr)
            set.add(num);
        return set;
    }

    public static void setOperations(Set<Integer> s1, Set<Integer> s2, int choice) {
        switch (choice) {
            case 1: // Union
                Set<Integer> union = new HashSet<>(s1);
                union.addAll(s2);
                System.out.println("Union: " + union);
                break;
            case 2: // Intersection
                Set<Integer> inter = new HashSet<>(s1);
                inter.retainAll(s2);
                System.out.println("Intersection: " + inter);
                break;
            case 3: // Difference
                Set<Integer> diff = new HashSet<>(s1);
                diff.removeAll(s2);
                System.out.println("Difference (s1 - s2): " + diff);
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Set<Integer> set = new HashSet<>();

        set.add(10);
        set.add(20);
        set.add(30);

        System.out.println("Elements in Set:");
        Iterator<Integer> it = set.iterator();
        while (it.hasNext())
            System.out.print(it.next() + " ");
        System.out.println();

        System.out.print("Enter number to check: ");
        int num = sc.nextInt();
        if (set.contains(num))
            System.out.println(num + " exists in set.");
        else
            System.out.println(num + " does not exist in set.");

        System.out.print("Enter number to remove: ");
        int rem = sc.nextInt();
        if (set.remove(rem))
            System.out.println(rem + " removed successfully.");
        else
            System.out.println("Element not found.");

        int[] arr = { 1, 2, 2, 3, 4, 4, 5 };
        Set<Integer> newSet = arrayToSet(arr);
        System.out.println("Set from array (duplicates removed): " + newSet);

        Set<Integer> s1 = new HashSet<>(Arrays.asList(1, 2, 3, 4));
        Set<Integer> s2 = new HashSet<>(Arrays.asList(3, 4, 5, 6));
        System.out.println("\nSet1: " + s1);
        System.out.println("Set2: " + s2);

        System.out.println("Choose: 1=Union, 2=Intersection, 3=Difference");
        int choice = sc.nextInt();
        setOperations(s1, s2, choice);

        sc.close();
    }
}
