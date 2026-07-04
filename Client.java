import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.ArrayList;

public class Client extends Application {

    private static final String SERVER_HOST = "localhost";

    private final ListView<String> studentListView =
            new ListView<>();

    private final Label statusLabel =
            new Label("Click \"Load Students\" to fetch data.");

    @Override
    public void start(Stage stage) {

        Button loadButton = new Button("Load Students");
        loadButton.setOnAction(e -> loadStudents());

        VBox topBox = new VBox(10,
                new Label("Student Records (via RMI)"),
                loadButton,
                statusLabel);
        topBox.setPadding(new Insets(10));

        BorderPane root = new BorderPane();
        root.setTop(topBox);
        root.setCenter(studentListView);

        Scene scene = new Scene(root, 480, 400);
        stage.setTitle("Student RMI Client");
        stage.setScene(scene);
        stage.show();
    }

    private void loadStudents() {

        try {

            Registry registry =
                    LocateRegistry.getRegistry(
                            SERVER_HOST, 1099);

            Studentservice service =
                    (Studentservice) registry.lookup(
                            "Studentservice");

            ArrayList<Student> students =
                    service.getStudents();

            ObservableList<String> rows =
                    FXCollections.observableArrayList();

            for (Student s : students) {
                rows.add(s.toString());
            }

            studentListView.setItems(rows);

            statusLabel.setText(
                    "Loaded " + students.size()
                            + " student(s).");
        }
        catch (Exception e) {

            e.printStackTrace();

            statusLabel.setText(
                    "Failed to load students. See console.");

            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("RMI Error");
            alert.setHeaderText(
                    "Could not retrieve student data");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}