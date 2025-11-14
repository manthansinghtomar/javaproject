import java.rmi.Remote;
import java.rmi.RemoteException;

// Remote interface jo remote method declare karta hai
public interface Hello extends Remote {
    String sayHello() throws RemoteException;
}
