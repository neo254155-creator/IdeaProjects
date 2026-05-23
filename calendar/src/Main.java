import java.util.Scanner;
import java.time.YearMonth;
class Calendar{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter year ");
        int year = scanner.nextInt();

        System.out.print("Enter month (1-12): ");
        int month = scanner.nextInt();


        if (month < 1 || month > 12) {
            System.out.println("Invalid month. Please run the program again with a valid month!");
            return;
        }


        printCalendar(year, month);

        scanner.close();
    }

    public static void printCalendar(int year, int month) {

        YearMonth yearMonth = YearMonth.of(year, month);
        int daysInMonth = yearMonth.lengthOfMonth();
        int startDay = yearMonth.atDay(1).getDayOfWeek().getValue();

        System.out.println("\nCalendar for " + yearMonth.getMonth() + " " + year);
        System.out.println("Mo Tu We Th Fr Sa Su");


        for (int i = 1; i < startDay; i++) {
            System.out.print("   ");
        }


        for (int day = 1; day <= daysInMonth; day++) {
            System.out.printf("%2d ", day);


            if ((startDay + day - 1) % 7 == 0) {
                System.out.println();
            }
        }

        System.out.println();
    }
}