package lesson_4.homework.level_06_middle.task3;

import java.util.Scanner;

public class DayOfTheWeek {

    static void main() {
        System.out.println("Enter the day of the week");
        int day = new Scanner(System.in).nextInt();
        printDayOfTheWeek(day);
    }

    public static void printDayOfTheWeek(int day) {
        switch (day) {
            case 1 -> System.out.println("Monday");
            case 2 -> System.out.println("Tuesday");
            case 3 -> System.out.println("Wednesday");
            case 4 -> System.out.println("Thursday");
            case 5 -> System.out.println("Friday");
            case 6 -> System.out.println("Saturday");
            case 7 -> System.out.println("Sunday");
            default -> System.out.println("Invalid day");
        }
    }
}
