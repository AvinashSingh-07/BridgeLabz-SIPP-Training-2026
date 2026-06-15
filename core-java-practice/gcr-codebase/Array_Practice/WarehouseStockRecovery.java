import java.util.Scanner;

public class WarehouseStockRecovery {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of products: ");
        int n = sc.nextInt();

        int[] stock = new int[n];

        int sum = 0;
        int count = 0;
        int missingIndex = -1;

        System.out.println("Enter stock quantities:");
        for (int i = 0; i < n; i++) {
            stock[i] = sc.nextInt();

            if (stock[i] == 0) {
                missingIndex = i;
            } else {
                sum += stock[i];
                count++;
            }
        }

        int average = sum / count;

        System.out.println("Missing stock found at position: " + (missingIndex + 1));
        System.out.println("Average stock of non-zero products: " + average);

        stock[missingIndex] = average;

        System.out.println("Updated Inventory:");
        for (int value : stock) {
            System.out.print(value + " ");
        }
    }
}