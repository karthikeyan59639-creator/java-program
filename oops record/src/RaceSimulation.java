

import java.util.Scanner;

public class RaceSimulation {

    String model;
    String color;

    void start() {
        System.out.println(model + " (" + color + ") has started.");
    }

    void stop() {
        System.out.println(model + " (" + color + ") has stopped.");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Test Case Number: ");
        int tc = sc.nextInt();
        sc.nextLine();

        RaceSimulation car = new RaceSimulation();

        if (tc == 1) {

            System.out.print("Enter model: ");
            car.model = sc.nextLine();

            System.out.print("Enter color: ");
            car.color = sc.nextLine();

            car.start();
            car.stop();

        } else if (tc == 2) {

            car.start();

        } else if (tc == 3) {

            System.out.print("Enter model: ");
            car.model = sc.nextLine();

            System.out.print("Enter color: ");
            car.color = sc.nextLine();

            car.start();

        } else if (tc == 4) {

            RaceSimulation c1 = new RaceSimulation();
            RaceSimulation c2 = new RaceSimulation();

            System.out.print("Enter model for car 1: ");
            c1.model = sc.nextLine();

            System.out.print("Enter color for car 1: ");
            c1.color = sc.nextLine();

            System.out.print("Enter model for car 2: ");
            c2.model = sc.nextLine();

            System.out.print("Enter color for car 2: ");
            c2.color = sc.nextLine();

            c1.start();
            c2.start();

        } else if (tc == 5) {

            System.out.print("Enter model: ");
            car.model = sc.nextLine();

            System.out.print("Enter color: ");
            car.color = sc.nextLine();

            car.start();

        } else if (tc == 6) {

            System.out.print("Enter model: ");
            car.model = sc.nextLine();

            System.out.print("Enter color: ");
            car.color = sc.nextLine();

            car.stop();

        } else if (tc == 7) {

            System.out.print("Enter model: ");
            car.model = sc.nextLine();

            System.out.print("Enter first color: ");
            car.color = sc.nextLine();

            car.start();

            System.out.print("Enter new color: ");
            car.color = sc.nextLine();

            car.start();

        } else if (tc == 8) {

            System.out.print("Enter model: ");
            car.model = sc.nextLine();

            System.out.print("Enter color: ");
            car.color = sc.nextLine();

            car.start();

        } else if (tc == 9) {

            System.out.print("Enter model: ");
            car.model = sc.nextLine();

            System.out.print("Enter color: ");
            car.color = sc.nextLine();

            car.start();
            car.start();

        } else if (tc == 10) {

            System.out.print("Enter model: ");
            car.model = sc.nextLine();

            System.out.print("Enter color: ");
            car.color = sc.nextLine();

            car.start();
            car.stop();
            car.start();

        } else {

            System.out.println("Invalid Test Case");
        }

        System.out.println("======================");
        System.out.println("NAME: A. Karthikeyan");
        System.out.println("REG.NO: 2117250020186");
        System.out.println("======================");

        sc.close();
    }
}