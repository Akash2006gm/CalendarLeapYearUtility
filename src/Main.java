
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Creating CalendarUtility object
        CalendarUtility utility = new CalendarUtility();

        System.out.println("==================================");
        System.out.println("   CALENDAR & LEAP YEAR UTILITY");
        System.out.println("==================================");

        // Taking date input
        System.out.print("Enter day: ");
        int day = sc.nextInt();

        System.out.print("Enter month: ");
        int month = sc.nextInt();

        System.out.print("Enter year: ");
        int year = sc.nextInt();

        // Validating date
        if (utility.validateDate(day, month, year)) {

            // Calculating results
            boolean leap = utility.isLeapYear(year);

            int dayNumber =
                utility.calculateDayNumber(day, month, year);

            int remainingDays =
                utility.calculateRemainingDays(day, month, year);

            String weekday =
                utility.findDayOfWeek(day, month, year);

            // Displaying results
            System.out.println("\n========== DATE DETAILS ==========");

            System.out.println("Entered Date: " +
                day + "/" + month + "/" + year);

            System.out.println("Valid Date: Yes");

            System.out.println("Leap Year: " +
                (leap ? "Yes" : "No"));

            System.out.println("Day Number: " + dayNumber);

            System.out.println("Days Remaining: " + remainingDays);

            System.out.println("Day of Week: " + weekday);

            System.out.println("==================================");
        }
        else {
            System.out.println("\nInvalid Date!");
            System.out.println("Please enter a correct date.");
        }

        sc.close();
    }
}
