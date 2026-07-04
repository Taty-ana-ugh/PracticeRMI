import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Server {

    public static void main(String[] args) {

        try {

            // Try to create the registry; if it already exists,
            // connect to the existing one instead.
            Registry registry;
            try {
                registry = LocateRegistry.createRegistry(1099);
                System.out.println("RMI Registry created on port 1099.");
            } catch (RemoteException e) {
                registry = LocateRegistry.getRegistry(1099);
                System.out.println("RMI Registry already running, reusing it.");
            }

            Studentserviceimpl service =
                    new Studentserviceimpl();

            registry.rebind("Studentservice", service);

            System.out.println(
                    "Student RMI Server Running...");
        }

        catch (Exception e) {
            e.printStackTrace();
        }
    }
}