package lesson_4.homework.level_06_middle.task_1;

import java.util.Scanner;

public class SeasonOfTheYear {

    static void main() {
        System.out.println("Enter a month: ");
        int month = new Scanner(System.in).nextInt();
        printSeason(month);
    }

    public static void printSeason(int month) {
        switch (month) {
            case 12, 1, 2 -> System.out.println("Winter");
            case 3, 4, 5 -> System.out.println("Spring");
            case 6, 7, 8 -> System.out.println("Summer");
            case 9, 10, 11 -> System.out.println("Autumn");
            default -> System.out.println("Unknown");
        }
    }
}
