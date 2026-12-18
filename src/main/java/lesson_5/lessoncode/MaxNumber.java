package lesson_5.lessoncode;

public class MaxNumber {

    public int findMax(int number1, int number2) {
        return number1 > number2 ? number1 : number2;
    }

    public int findMax(int number1, int number2, int number3) {
        return findMax(number1, findMax(number2, number3));
    }
}
