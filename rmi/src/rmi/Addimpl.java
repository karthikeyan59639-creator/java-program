package rmi;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class Addimpl extends UnicastRemoteObject implements Addinterface {

    private static final long serialVersionUID = 1L;

    public Addimpl() throws RemoteException {
        super();
    }

    public int add(int a, int b) throws RemoteException {
        return a + b;
    }
}