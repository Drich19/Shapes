import java.util.Scanner;

public class Pyramid extends Shape3D {
    private double baseLength;
    private double baseWidth;
    private double height;

    public Pyramid(double baseLength, double baseWidth, double height) {
        super("Pyramid");
        Scanner sc = new Scanner(System.in);

        while (baseLength <= 0 || baseWidth <= 0 || height <= 0) {
            System.out.println("⚠️ Invalid! All dimensions must be greater than zero.");
            System.out.print("Enter base length: ");
            baseLength = sc.nextDouble();
            System.out.print("Enter base width: ");
            baseWidth = sc.nextDouble();
            System.out.print("Enter height: ");
            height = sc.nextDouble();
        }

        this.baseLength = baseLength;
        this.baseWidth = baseWidth;
        this.height = height;
        System.out.println("✅ Valid dimensions accepted!\n");
    }

    public double volume() {
        double baseArea = baseLength * baseWidth;
        return (1.0 / 3.0) * baseArea * height;
    }

    public double surfaceArea() {
        double baseArea = baseLength * baseWidth;
        double slantL = Math.sqrt(Math.pow(baseLength / 2, 2) + Math.pow(height, 2));
        double slantW = Math.sqrt(Math.pow(baseWidth / 2, 2) + Math.pow(height, 2));
        double lateral = (baseLength * slantW) + (baseWidth * slantL);
        return baseArea + lateral;
    }
}