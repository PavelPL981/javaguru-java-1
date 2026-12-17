package lesson_4.homework.level_5_middle;

import java.util.Scanner;

/**
 * Расчёт комиссии за использование кредитной карты.
 * Банк взимает комиссию за снятие наличных с кредитной карты.
 * Если сумма снятия меньше 1000 евро, комиссия составляет 3% от суммы.
 * Если сумма от 1000 до 5000 евро, комиссия 4%.
 * Если сумма 5000 евро и больше, комиссия 5%.
 * Программа должна принимать сумму снятия и выводить сумму комиссии.
 */


public class CreditCardFeesCalculator {

    static void main() {
        System.out.println("Enter cache sum: ");
        int cashSum = new Scanner(System.in).nextInt();

        double commission = 0;

        if (cashSum < 1000) {
            commission = (double) cashSum * 0.03;
        }

        if (cashSum >= 1000 && cashSum < 5000) {
            commission = (double) cashSum * 0.04;
        }

        if (cashSum >= 5000) {
            commission = (double) cashSum * 0.05;
        }

        System.out.println("Commission = " + commission);
    }
}
