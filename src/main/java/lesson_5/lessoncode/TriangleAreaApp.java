package lesson_5.lessoncode;

public class TriangleAreaApp {

    static void main() {
        TriangleArea triangle = new TriangleArea();
        boolean isExist = triangle.checkTriangle(10, 12, 8);
        System.out.println(isExist);

        double area = triangle.calculateArea(10, 12, 8);
        System.out.println(area);
    }
}
