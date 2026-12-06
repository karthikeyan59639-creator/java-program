package rmi;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Addserver {

    public static void main(String[] args) {

        try {
            Addimpl obj = new Addimpl();

            Registry registry = LocateRegistry.createRegistry(2003);

            registry.rebind("AddService", obj);

            System.out.println("RMI Server is running...");
        }
        catch (Exception e) {
            System.out.println("Server Error: " + e);
        }
    }
}