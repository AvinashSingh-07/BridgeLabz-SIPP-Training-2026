import java.util.Scanner;

public class CinemaSeatAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total seats: ");
        int n = sc.nextInt();

        int[] seats = new int[n];

        System.out.println("Enter seat status (0=Empty, 1=Booked):");
        for (int i = 0; i < n; i++) {
            seats[i] = sc.nextInt();
        }

        int booked = 0, available = 0;

        int maxLength = 0;
        int currentLength = 0;

        int start = -1, end = -1;
        int tempStart = 0;

        for (int i = 0; i < n; i++) {

            if (seats[i] == 1)
                booked++;
            else
                available++;

            if (seats[i] == 0) {
                if (currentLength == 0)
                    tempStart = i;

                currentLength++;

                if (currentLength > maxLength) {
                    maxLength = currentLength;
                    start = tempStart;
                    end = i;
                }
            } else {
                currentLength = 0;
            }
        }

        System.out.println("Booked Seats: " + booked);
        System.out.println("Available Seats: " + available);

        System.out.println("Longest Empty Block:");
        System.out.println("Start Position: " + (start + 1));
        System.out.println("End Position: " + (end + 1));

        if (maxLength >= 5)
            System.out.println("Yes, a group of 5 people can sit together.");
        else
            System.out.println("No, a group of 5 people cannot sit together.");
    }
}