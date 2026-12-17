package lesson_4.homework.level_06_middle.task_2;

/**
 * Перевод чисел в римские цифры.
 * Напишите программу, которая принимает на вход число от 1 до 10
 * и выводит его эквивалент в виде римской цифры.
 * Используйте switch для определения соответствующей римской цифры.
 */

import java.util.Scanner;

public class RomanNumerals {

    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter number from 1 to 10: ");
        int number = scanner.nextInt();

        switch (number) {
            case 1: {
                System.out.println("I");
                break;
            }
            case 2: {
                System.out.println("II");
                break;
            }
            case 3: {
                System.out.println("III");
                break;
            }
            case 4: {
                System.out.println("IV");
                break;
            }
            case 5: {
                System.out.println("V");
                break;
            }
            case 6: {
                System.out.println("VI");
                break;
            }
            case 7: {
                System.out.println("VII");
                break;
            }
            case 8: {
                System.out.println("VIII");
                break;
            }
            case 9: {
                System.out.println("IX");
                break;
            }
            case 10: {
                System.out.println("X");
                break;
            }
            default: {
                System.out.println("Error");
            }
        }
    }
}
