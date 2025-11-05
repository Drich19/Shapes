import java.util.Scanner;

public class Sphere extends Shape3D {
    private double radius;

    public Sphere(double radius) {
        super("Sphere");
        Scanner sc = new Scanner(System.in);

        while (radius <= 0) {
            System.out.println("⚠️ Invalid! Radius must be greater than zero.");
            System.out.print("Enter radius: ");
            radius = sc.nextDouble();
        }

        this.radius = radius;
        System.out.println("✅ Valid radius accepted!\n");
    }

    public double volume() {
        return (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
    }

    public double surfaceArea() {
        return 4 * Math.PI * radius * radius;
    }
}