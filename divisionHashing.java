import java.util.*;

public class divisionHashing {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice = 0;

        // ===== MENU WITH TRY-CATCH =====
        while (true) {
            try {
                System.out.println("1 = Linear Probing");
                System.out.println("2 = Separate Chaining");
                System.out.print("Select a number: ");
                choice = sc.nextInt();
                sc.nextLine(); // clear buffer

                if (choice == 1 || choice == 2)
                    break;
                else
                    System.out.println("Invalid choice. Try again.\n");

            } catch (Exception e) {
                System.out.println("Invalid input. Enter a number.\n");
                sc.nextLine();
            }
        }

        // ===== TABLE SIZE =====
        int size;
        while (true) {
            try {
                System.out.print("\nEnter Table Size: ");
                size = sc.nextInt();
                sc.nextLine();
                break;
            } catch (Exception e) {
                System.out.println("Invalid input. Enter an integer.");
                sc.nextLine();
            }
        }

        // ===== VALUES =====
        System.out.print("Enter values (comma separated): ");
        String input = sc.nextLine();
        String[] values = input.split(",");

        // ===== SWITCH CASE =====
        switch (choice) {

            // ===== LINEAR PROBING =====
            case 1:
                int[] table = new int[size];

                for (int i = 0; i < values.length; i++) {
                    int key = Integer.parseInt(values[i].trim());
                    int index = key % size;

                    System.out.println("\nh[" + key + "] = " +
                            key + " mod " + size + " = " + index);

                    if (table[index] == 0) {
                        table[index] = key;
                        printLinear(table);
                    } else {
                        System.out.println("Collision at index " + index);

                        int j = 1;
                        while (true) {
                            int newIndex = (index + j) % size;
                            System.out.println("(" + index + "+" + j +
                                    ") mod " + size + " = " + newIndex);

                            if (table[newIndex] == 0) {
                                table[newIndex] = key;
                                printLinear(table);
                                break;
                            } else {
                                System.out.println("Collision at index " + newIndex);
                            }
                            j++;
                        }
                    }
                }
                break;

            // ===== SEPARATE CHAINING =====
            case 2:
                LinkedList<Integer>[] chain = new LinkedList[size];

                for (int i = 0; i < size; i++)
                    chain[i] = new LinkedList<>();

                for (int i = 0; i < values.length; i++) {
                    int key = Integer.parseInt(values[i].trim());
                    int index = key % size;

                    System.out.println("\nh[" + key + "] = " +
                            key + " mod " + size + " = " + index);

                    chain[index].add(key);
                    printChain(chain);
                }
                break;
        }

        sc.close();
    }

    // ===== PRINT LINEAR TABLE =====
    static void printLinear(int[] table) {
        System.out.print("[");
        for (int i = 0; i < table.length; i++) {
            System.out.print(table[i]);
            if (i < table.length - 1)
                System.out.print(",");
        }
        System.out.println("]");
    }

    // ===== PRINT CHAIN TABLE =====
    static void printChain(LinkedList<Integer>[] table) {
        for (int i = 0; i < table.length; i++) {
            System.out.print(i + " -> ");
            if (table[i].isEmpty())
                System.out.println("null");
            else
                System.out.println(table[i]);
        }
    }
}
