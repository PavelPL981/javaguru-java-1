package lesson_5.lessoncode;

public class TriangleArea {

    public boolean checkTriangle(double a, double b, double c) {
        return (a < (b + c)) && (b < (a + c)) && (c < (a + b));
    }

    public double calculateSemiPerimeter(double a, double b, double c) {
        return (a + b + c) / 2;
    }

    public double calculateArea(double a, double b, double c) {
        double p = calculateSemiPerimeter(a, b, c);
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }
}
