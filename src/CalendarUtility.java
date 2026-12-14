
import java.time.LocalDate;

public class CalendarUtility {

    // Check whether a year is a leap year
    public boolean isLeapYear(int year) {

        if (year % 400 == 0) {
            return true;
        }
        else if (year % 100 == 0) {
            return false;
        }
        else if (year % 4 == 0) {
            return true;
        }
        else {
            return false;
        }
    }

    // Validate the entered date
    public boolean validateDate(int day, int month, int year) {

        if (year <= 0 || month < 1 || month > 12 || day < 1) {
            return false;
        }

        int[] daysInMonth = {
            31, 28, 31, 30, 31, 30,
            31, 31, 30, 31, 30, 31
        };

        if (isLeapYear(year)) {
            daysInMonth[1] = 29;
        }

        if (day > daysInMonth[month - 1]) {
            return false;
        }

        return true;
    }

    // Find the day of the week
    public String findDayOfWeek(int day, int month, int year) {

        LocalDate date = LocalDate.of(year, month, day);

        return date.getDayOfWeek().toString();
    }

    // Calculate day number in the year
    public int calculateDayNumber(int day, int month, int year) {

        int[] daysInMonth = {
            31, 28, 31, 30, 31, 30,
            31, 31, 30, 31, 30, 31
        };

        if (isLeapYear(year)) {
            daysInMonth[1] = 29;
        }

        int dayNumber = 0;

        for (int i = 0; i < month - 1; i++) {
            dayNumber += daysInMonth[i];
        }

        dayNumber += day;

        return dayNumber;
    }

    // Calculate remaining days in the year
    public int calculateRemainingDays(int day, int month, int year) {

        int totalDays;

        if (isLeapYear(year)) {
            totalDays = 366;
        }
        else {
            totalDays = 365;
        }

        int dayNumber = calculateDayNumber(day, month, year);

        return totalDays - dayNumber;
    }
}
