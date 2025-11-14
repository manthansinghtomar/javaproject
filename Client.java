import java.rmi.*;

public class Client {
    public static void main(String args[]) {
        try {
            // Server se object lookup kar rahe hain
            Hello h = (Hello) Naming.lookup("rmi://localhost/HelloServer");
            System.out.println("Message from Server: " + h.sayHello());
        } catch (Exception e) {
            System.out.println("Client Error: " + e);
        }
    }
}
