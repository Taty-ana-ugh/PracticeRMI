import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.ArrayList;

public interface Studentservice extends Remote {

    ArrayList<Student> getStudents()
            throws RemoteException;
}