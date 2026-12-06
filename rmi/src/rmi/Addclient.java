package rmi;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class Addclient {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            Registry registry = LocateRegistry.getRegistry("localhost", 2003);
            Addinterface obj = (Addinterface) registry.lookup("AddService");

            System.out.print("Enter first number: ");
            int a = sc.nextInt();

            System.out.print("Enter second number: ");
            int b = sc.nextInt();

            int result = obj.add(a, b);
            System.out.println("Addition Result = " + result);
        } catch (Exception e) {
            System.out.println("Client Error: " + e);
            e.printStackTrace();
        }
    }
}