import java.util.Scanner;

public class Cube extends Shape3D {
    private double side;

    public Cube(double side) {
        super("Cube");
        Scanner sc = new Scanner(System.in);

        while (side <= 0) {
            System.out.println("⚠️ Invalid! Side must be greater than zero.");
            System.out.print("Enter side length: ");
            side = sc.nextDouble();
        }

        this.side = side;
        System.out.println("✅ Valid side accepted!\n");
    }

    public double volume() {
        return side * side * side;
    }

    public double surfaceArea() {
        return 6 * side * side;
    }
}