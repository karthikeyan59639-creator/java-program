import java.util.Scanner;

public class PrimeCheck {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Name: A. Karthikeyan");
        System.out.println("Register No: 2117250020186");

        try {
            System.out.print("Enter N: ");
            int n = sc.nextInt();

            boolean isPrime = true;

            if (n <= 1) {
                isPrime = false;
            } else {
                for (int i = 2; i <= Math.sqrt(n); i++) {
                    if (n % i == 0) {
                        isPrime = false;
                        break;
                    }
                }
            }

            if (isPrime) {
                System.out.println(n + " is Prime");
            } else {
                System.out.println(n + " is Not Prime");
            }

        } catch (Exception e) {
            System.out.println("Invalid input! Please enter a valid integer.");
        }

        sc.close();
    }
}