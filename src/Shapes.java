import java.util.Scanner;

public class Shapes {
    private final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        new Shapes().run();
    }

    private void run() {
        System.out.println("=== SHAPES CALCULATOR ===");

        boolean again;
        do {
            // main menu
            System.out.println("\n[MAIN MENU]");
            System.out.println(" 1) 2D Shapes");
            System.out.println(" 2) 3D Shapes");
            System.out.println(" 3) Exit");
            System.out.print("Choose [1-3] and press Enter: ");

            int group = readInt();

            switch (group) {
                case 1 -> handle2D();
                case 2 -> handle3D();
                case 3 -> {
                    System.out.println("Thank you! Program will exit now.");
                    return;
                }
                default -> System.out.println("Invalid choice. Please pick 1, 2, or 3.");
            }

            System.out.print("\nDo you want to make another transaction? (y/n): ");
            String ans = sc.next().trim().toLowerCase();
            again = ans.equals("y") || ans.equals("yes");

        } while (again);

        System.out.println("Goodbye!");
    }

    // 2D SHAPES
    private void handle2D() {
        System.out.println("\n[2D SHAPES]");
        System.out.println(" 1) Rectangle");
        System.out.println(" 2) Triangle");
        System.out.println(" 3) Circle");
        System.out.print("Choose [1-3]: ");
        int shapeChoice = readInt();

        System.out.println("\nWhat do you want to compute?");
        System.out.println(" 1) Perimeter");
        System.out.println(" 2) Area");
        System.out.print("Choose [1-2]: ");
        int computeChoice = readInt();

        Shape2D shape2D = null;

        switch (shapeChoice) {
            case 1 -> {
                System.out.println("\nYou chose: Rectangle");
                System.out.print("Enter length: ");
                double length = readDouble();
                System.out.print("Enter width: ");
                double width = readDouble();
                shape2D = new Rectangle(length, width);
            }
            case 2 -> {
                System.out.println("\nYou chose: Triangle");
                System.out.println("Note: For perimeter, provide a,b,c. For area, base & height.");
                System.out.print("Enter side a: ");
                double a = readDouble();
                System.out.print("Enter side b: ");
                double b = readDouble();
                System.out.print("Enter side c: ");
                double c = readDouble();
                System.out.print("Enter base (for area): ");
                double base = readDouble();
                System.out.print("Enter height (for area): ");
                double height = readDouble();
                shape2D = new Triangle(a, b, c, base, height);
            }
            case 3 -> {
                System.out.println("\nYou chose: Circle");
                System.out.print("Enter radius: ");
                double radius = readDouble();
                shape2D = new Circle(radius);
            }
            default -> {
                System.out.println("Invalid 2D shape choice.");
                return;
            }
        }

        if (computeChoice == 1) {
            System.out.printf("Perimeter of %s = %.4f%n", shape2D.getName(), shape2D.perimeter());
        } else if (computeChoice == 2) {
            System.out.printf("Area of %s = %.4f%n", shape2D.getName(), shape2D.area());
        } else {
            System.out.println("Invalid compute choice (pick 1 or 2).");
        }
    }

    // 3D SHAPES
    private void handle3D() {
        System.out.println("\n[3D SHAPES]");
        System.out.println(" 1) Cube");
        System.out.println(" 2) Sphere");
        System.out.println(" 3) Pyramid (rectangular base)");
        System.out.print("Choose [1-3]: ");
        int shapeChoice = readInt();

        System.out.println("\nWhat do you want to compute?");
        System.out.println(" 1) Volume");
        System.out.println(" 2) Surface Area");
        System.out.print("Choose [1-2]: ");
        int computeChoice = readInt();

        Shape3D shape3D = null;

        switch (shapeChoice) {
            case 1 -> {
                System.out.println("\nYou chose: Cube");
                System.out.print("Enter edge length (a): ");
                double edge = readDouble();
                shape3D = new Cube(edge);
            }
            case 2 -> {
                System.out.println("\nYou chose: Sphere");
                System.out.print("Enter radius: ");
                double radius = readDouble();
                shape3D = new Sphere(radius);
            }
            case 3 -> {
                System.out.println("\nYou chose: Pyramid (rectangular base)");
                System.out.print("Enter base length: ");
                double baseLength = readDouble();
                System.out.print("Enter base width: ");
                double baseWidth = readDouble();
                System.out.print("Enter height: ");
                double height = readDouble();
                shape3D = new Pyramid(baseLength, baseWidth, height);
            }
            default -> {
                System.out.println("Invalid 3D shape choice.");
                return;
            }
        }

        if (computeChoice == 1) {
            System.out.printf("Volume of %s = %.4f%n", shape3D.getName(), shape3D.volume());
        } else if (computeChoice == 2) {
            System.out.printf("Surface Area of %s = %.4f%n", shape3D.getName(), shape3D.surfaceArea());
        } else {
            System.out.println("Invalid compute choice (pick 1 or 2).");
        }
    }

    // Error Handling
    private int readInt() {
        while (!sc.hasNextInt()) {
            System.out.print("Please enter a whole number: ");
            sc.next(); // skip invalid
        }
        return sc.nextInt();
    }

    private double readDouble() {
        while (!sc.hasNextDouble()) {
            System.out.print("Please enter a valid number: ");
            sc.next(); // skip invalid
        }
        return sc.nextDouble();
    }
}