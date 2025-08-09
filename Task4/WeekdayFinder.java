import java.util.Scanner;

public class WeekdayFinder {
    public static void main(String[] args) {
        String[] weekdays = {
            "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"
        };

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter day index (0-6): ");
            int index = sc.nextInt();

            // Access day name from array
            System.out.println("Day: " + weekdays[index]);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Please enter a number between 0 and 6 only.");
        }

        sc.close();
    }
}

