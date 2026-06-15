import java.util.Scanner;

public class StudentMarksAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        int[] marks = new int[n];
        int sum = 0;
        int highest, lowest, countAbove75 = 0;

        System.out.println("Enter marks:");
        for (int i = 0; i < n; i++) {5
            marks[i] = sc.nextInt();
            sum += marks[i];
        }

        highest = lowest = marks[0];

        for (int mark : marks) {
            if (mark > highest)
                highest = mark;

            if (mark < lowest)
                lowest = mark;

            if (mark > 75)
                countAbove75++;
        }

        double average = (double) sum / n;

        System.out.println("Highest Marks: " + highest);
        System.out.println("Lowest Marks: " + lowest);
        System.out.println("Students scoring above 75: " + countAbove75);
        System.out.println("Average Marks: " + average);

        System.out.println("Marks greater than average:");
        for (int mark : marks) {
            if (mark > average)
                System.out.print(mark + " ");
        }
    }
}