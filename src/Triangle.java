import java.util.Scanner;

public class Triangle extends Shape2D {
    private double a, b, c;
    private double base, height;

    public Triangle(double a, double b, double c, double base, double height) {
        super("Triangle");
        Scanner sc = new Scanner(System.in);

        // check positive
        while (a <= 0 || b <= 0 || c <= 0 || base <= 0 || height <= 0) {
            System.out.println("⚠️ All sides, base, and height must be positive numbers.");
            System.out.print("Enter side a: "); a = sc.nextDouble();
            System.out.print("Enter side b: "); b = sc.nextDouble();
            System.out.print("Enter side c: "); c = sc.nextDouble();
            System.out.print("Enter base: "); base = sc.nextDouble();
            System.out.print("Enter height: "); height = sc.nextDouble();
        }

        // triangle inequality rule
        while (a + b <= c || a + c <= b || b + c <= a) {
            System.out.println("\n⚠️ Invalid sides — these cannot form a triangle!");
            System.out.println("Guide: The sum of any two sides must be greater than the third side.");
            System.out.print("Enter side a: "); a = sc.nextDouble();
            System.out.print("Enter side b: "); b = sc.nextDouble();
            System.out.print("Enter side c: "); c = sc.nextDouble();
        }

        this.a = a;
        this.b = b;
        this.c = c;
        this.base = base;
        this.height = height;

        System.out.println("✅ Valid triangle accepted!\n");
    }

    public double area() {
        return 0.5 * base * height;
    }

    public double perimeter() {
        return a + b + c;
    }
}