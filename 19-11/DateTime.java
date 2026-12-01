import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;
public class DateTime {
    public static void main(String[] args) {
        LocalDate driveDate=LocalDate.of(2026,11,18);
        System.out.println("Drive date :"+driveDate);
        System.out.println("Day of week :"+ driveDate.getDayOfWeek());
        System.out.println("Day of year :"+ driveDate.getDayOfYear());
        System.out.println("Days in month :"+ driveDate.lengthOfMonth());
        System.out.println("Leap Year? :"+ driveDate.isLeapYear());
    }
}
