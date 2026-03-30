import java.util.Scanner;
public class EquationSolver {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("----- Equation Solver -----");
        System.out.println("1. First-degree equation (ax + b = 0)");
        System.out.println("2. System of first-degree equations (2 variables)");
        System.out.println("3. Second-degree equation (ax^2 + bx + c = 0)");
        System.out.print("Choose an option: ");
        int choice = scanner.nextInt();
        switch (choice) {
            case 1:
                solveLinearEquation(scanner);
                break;
            case 2:
                solveLinearSystem(scanner);
                break;
            case 3:
                solveQuadraticEquation(scanner);
                break;
            default:
                System.out.println("Invalid choice!");
        }
        scanner.close();
    }
    public static void solveLinearEquation(Scanner sc) {
        System.out.print("Enter a: ");
        double a = sc.nextDouble();
        System.out.print("Enter b: ");
        double b = sc.nextDouble();
        if (a == 0) {
            if (b == 0) System.out.println("Infinitely many solutions.");
            else System.out.println("No solution.");
        } else {
            System.out.println("Solution x = " + (-b / a));
        }
    }
    public static void solveLinearSystem(Scanner sc) {
        System.out.println("Format: a11*x1 + a12*x2 = b1 | a21*x1 + a22*x2 = b2");
        System.out.print("Enter a11, a12, b1: ");
        double a11 = sc.nextDouble(); double a12 = sc.nextDouble(); double b1 = sc.nextDouble();
        System.out.print("Enter a21, a22, b2: ");
        double a21 = sc.nextDouble(); double a22 = sc.nextDouble(); double b2 = sc.nextDouble();
        double D = a11 * a22 - a21 * a12;
        double D1 = b1 * a22 - b2 * a12;
        double D2 = a11 * b2 - a21 * b1;
        if (D != 0) {
            System.out.println("Solution: x1 = " + (D1 / D) + ", x2 = " + (D2 / D));
        } else {
            if (D1 == 0 && D2 == 0) System.out.println("Infinitely many solutions.");
            else System.out.println("No solution.");
        }
    }
    public static void solveQuadraticEquation(Scanner sc) {
        System.out.print("Enter a, b, c: ");
        double a = sc.nextDouble(); double b = sc.nextDouble(); double c = sc.nextDouble();
        if (a == 0) {
            if (b == 0) {
                if (c == 0) System.out.println("Infinitely many solutions.");
                else System.out.println("No solution.");
            } else {
                System.out.println("Solution x = " + (-c / b));
            }
        } else {
            double delta = b * b - 4 * a * c;
            if (delta > 0) {
                double x1 = (-b + Math.sqrt(delta)) / (2 * a);
                double x2 = (-b - Math.sqrt(delta)) / (2 * a);
                System.out.println("Two distinct roots: x1 = " + x1 + ", x2 = " + x2);
            } else if (delta == 0) {
                System.out.println("Double root: x = " + (-b / (2 * a)));
            } else {
                System.out.println("No real root.");
            }
        }
    }
}
