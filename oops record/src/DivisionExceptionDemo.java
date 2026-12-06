import java.util.Scanner;
import java.util.InputMismatchException;

public class DivisionExceptionDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Student Details
        System.out.println("==============================");
        System.out.println("Name       : A Karthikeyan");
        System.out.println("Register No: 2117250020186");
        System.out.println("==============================");

        try {

            System.out.print("Enter numerator: ");
            int a = sc.nextInt();

            System.out.print("Enter denominator: ");
            int b = sc.nextInt();

            int result = a / b;

            System.out.println("Quotient = " + result);

        }
        catch (ArithmeticException e) {

            System.out.println("Exception: " + e.getMessage());

        }
        catch (InputMismatchException e) {

            System.out.println("Invalid Input");

        }
        finally {

            System.out.println("Program execution completed");

        }

        sc.close();
    }
}