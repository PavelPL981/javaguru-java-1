package lesson_5.lessoncode;


public class Calculator {

    public boolean checkIsEven(int number) {
        return (number % 2) == 0;
    }

    public boolean checkIsOdd(int number) {
        return (number % 2) != 0;
    }

    public double calculateAverage(int number1, int number2) {
        return (number1 + number2) / 2.0;
    }
}
