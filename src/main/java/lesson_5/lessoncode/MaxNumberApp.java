package lesson_5.lessoncode;

import java.util.Scanner;

public class MaxNumberApp {

    static void main() {
        System.out.println("Please enter two numbers");

        Scanner scanner = new Scanner(System.in);
        int number1 = scanner.nextInt();
        int number2 = scanner.nextInt();
        int number3 = scanner.nextInt();

        MaxNumber maxNumber = new MaxNumber();
        int result = maxNumber.findMax(number1, number2, number3);
        System.out.println(result);
    }
}
