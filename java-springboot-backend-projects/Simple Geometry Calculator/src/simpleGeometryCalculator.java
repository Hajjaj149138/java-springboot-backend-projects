import java.util.Scanner;

public class simpleGeometryCalculator {

    public static double getInput(String name, Scanner sc) {
        double value;
        while (true) {
            System.out.print("Enter " + name + ": ");
            value = sc.nextDouble();

            if (value < 0) {
                System.out.println("Invalid input! " + name + " cannot be negative. Please try again.");
            } else {
                break;
            }
        }
        return value;
    }

    public static double calculate(String type, double length, double width) {
        if (type.equalsIgnoreCase("area")) {
            return length * width;
        } else if (type.equalsIgnoreCase("perimeter")) {
            return 2 * (length + width);
        } else {
            System.out.println("Invalid calculation type.");
            return 0;
        }
    }

    public static void display(double length, double width, double area, double perimeter) {
        System.out.println("\n==============================");
        System.out.println("      GEOMETRY CALCULATOR     ");
        System.out.println("==============================");
        System.out.printf("%-12s : %.2f\n", "Length", length);
        System.out.printf("%-12s : %.2f\n", "Width", width);
        System.out.println("------------------------------");
        System.out.printf("%-12s : %.2f\n", "Area", area);
        System.out.printf("%-12s : %.2f\n", "Perimeter", perimeter);
        System.out.println("==============================");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Simple Geometry Calculator ===");

        double length = getInput("length", sc);
        double width = getInput("width", sc);

        double area = calculate("area", length, width);
        double perimeter = calculate("perimeter", length, width);

        display(length, width, area, perimeter);

        sc.close();
    }
}
