import java.rmi.*;
import java.rmi.server.*;

public class Server extends UnicastRemoteObject implements Hello {

    // Constructor
    Server() throws RemoteException {
        super();
    }

    // Remote method implementation
    public String sayHello() {
        return "Hello from RMI Server!";
    }

    public static void main(String args[]) {
        try {
            // Object create karke registry me bind kar rahe hain
            Server obj = new Server();
            Naming.rebind("rmi://localhost/HelloServer", obj);
            System.out.println("Server is ready...");
        } catch (Exception e) {
            System.out.println("Server Error: " + e);
        }
    }
}
