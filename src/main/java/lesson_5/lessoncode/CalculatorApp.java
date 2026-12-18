package lesson_5.lessoncode;

import java.util.Scanner;

public class CalculatorApp {

    static void main() {
        Calculator calculator = new Calculator();

        System.out.println("Enter the number");

        int number1 = new Scanner(System.in).nextInt();
        int number2 = new Scanner(System.in).nextInt();

        boolean isEven = calculator.checkIsEven(number1);
        boolean isOdd = calculator.checkIsOdd(number2);

        System.out.println("Even: " + isEven);
        System.out.println("Odd: " + isOdd);
        System.out.println("Average: " + calculator.calculateAverage(number1, number2));
    }
}
