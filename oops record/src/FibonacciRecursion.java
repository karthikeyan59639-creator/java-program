import java.util.Scanner;

public class FibonacciRecursion {

    static int count = 0;

    public static int fib(int n) {
        count++;

        if (n == 0)
            return 0;

        if (n == 1)
            return 1;

        return fib(n - 1) + fib(n - 2);
    }

    public static void printFibonacci(int n) {
        for (int i = 0; i < n; i++) {
            System.out.print(fib(i) + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Name: A. Karthikeyan");
        System.out.println("Register No: 2117250020186");

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid input");
        } else {
            count = 0;
            printFibonacci(n);
        }

        sc.close();
    }
}