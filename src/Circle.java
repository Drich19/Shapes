import java.util.Scanner;

public class Circle extends Shape2D {
    private double radius;

    public Circle(double radius) {
        super("Circle");
        Scanner sc = new Scanner(System.in);

        while (radius <= 0) {
            System.out.println("⚠️ Invalid! Radius must be greater than zero.");
            System.out.print("Enter radius: ");
            radius = sc.nextDouble();
        }

        this.radius = radius;
        System.out.println("✅ Valid radius accepted!\n");
    }

    public double area() {
        return Math.PI * radius * radius;
    }

    public double perimeter() {
        return 2 * Math.PI * radius;
    }
}