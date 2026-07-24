import java.util.Scanner;

public class Rectangle {
    double length, width;

    void calculateArea() {
        double area = length * width;
        double perimeter = 2 * (length + width);
        System.out.println("Perimeter of Rectangle: " + perimeter);
        System.out.println("Area of Rectangle: " + area);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Rectangle obj = new Rectangle();
        System.out.print("Enter length of rectangle: ");
        obj.length = scanner.nextDouble();
        System.out.print("Enter width of rectangle: ");
        obj.width = scanner.nextDouble();
        obj.calculateArea();
        scanner.close();
    }
}
