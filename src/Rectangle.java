import java.util.Scanner;

public class Rectangle extends Shape2D {
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        super("Rectangle");

        Scanner sc = new Scanner(System.in);
        while (length <= 0 || width <= 0) {
            System.out.println("⚠️ Invalid! Length and width must be greater than zero.");
            System.out.print("Enter length: ");
            length = sc.nextDouble();
            System.out.print("Enter width: ");
            width = sc.nextDouble();
        }

        this.length = length;
        this.width = width;
        System.out.println("✅ Valid dimensions accepted!\n");
    }

    public double area() {
        return length * width;
    }

    public double perimeter() {
        return 2 * (length + width);
    }
}