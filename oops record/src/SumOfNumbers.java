import java.util.Scanner;

public class SumOfNumbers {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Name: A. Karthikeyan");
        System.out.println("Register Number: 2117250020186");

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Invalid input: N cannot be negative.");
        } else {
            int sum = n * (n + 1) / 2;

            System.out.println("Sum from 1 to " + n + " is: " + sum);
        }

        sc.close();
    }
}