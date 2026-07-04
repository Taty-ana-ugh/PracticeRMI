import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class Studentserviceimpl
        extends UnicastRemoteObject
        implements Studentservice {

    // ---- MySQL connection details ----
    // Update these if your username/password/db name differ.
    private static final String DB_URL =
            "jdbc:mysql://localhost:3306/school";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "123456789";

    public Studentserviceimpl()
            throws RemoteException {

        super();
    }
        @Override
        public ArrayList<Student> getStudents()
                throws RemoteException {

        ArrayList<Student> students =
                new ArrayList<>();

        try {
                Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
                System.err.println("MySQL driver not found!");
                e.printStackTrace();
                return students;
        }

        try (Connection con =
                        DriverManager.getConnection(
                                DB_URL, DB_USER, DB_PASSWORD);
                Statement stmt =
                        con.createStatement();
                ResultSet rs =
                        stmt.executeQuery(
                                "SELECT * FROM student_data")) {

                while (rs.next()) {
                Student s = new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("course"),
                        rs.getInt("score"),
                        rs.getString("email")
                );
                students.add(s);
                }

        } catch (SQLException e) {
                System.err.println(
                        "Database error while fetching students:");
                e.printStackTrace();
        }

        return students;
        }
}