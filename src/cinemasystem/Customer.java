
package CinemaSystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Customer {

    public void show(Stage stageCostmer) {

        GridPane CostmerGrid = new GridPane();

        CostmerGrid.setAlignment(Pos.CENTER);
        CostmerGrid.setPadding(new Insets(20));
        CostmerGrid.setHgap(10);
        CostmerGrid.setVgap(15);

        Label title = new Label("Customer Information");

        Label idLabel = new Label("Customer ID:");
        TextField idField = new TextField();

        Label nameLabel = new Label("Customer Name:");
        TextField nameField = new TextField();

        Label phoneLabel = new Label("Phone:");
        TextField phoneField = new TextField();

        Button saveButton = new Button("Save");
        Button clearButton = new Button("Clear");

        CostmerGrid.add(title, 0, 0, 2, 1);

        CostmerGrid.add(idLabel, 0, 1);
        CostmerGrid.add(idField, 1, 1);

        CostmerGrid.add(nameLabel, 0, 2);
        CostmerGrid.add(nameField, 1, 2);

        CostmerGrid.add(phoneLabel, 0, 3);
        CostmerGrid.add(phoneField, 1, 3);

        CostmerGrid.add(saveButton, 0, 4);
        CostmerGrid.add(clearButton, 1, 4);

        clearButton.setOnAction(e -> {
            idField.clear();
            nameField.clear();
            phoneField.clear();
        });
         saveButton.setOnAction(e -> {

            String sql = "INSERT INTO Customers (id, name, phone) VALUES (?, ?, ?)";

            try {
                Connection conn = DriverManager.getConnection(
                   "jdbc:mysql://localhost:3306/cinebook", حط هنا يا كيرو!!!!! عشان تربط 
                    "root",
                    ""
                );

                PreparedStatement ps = conn.prepareStatement(sql);

                ps.setInt(1, Integer.parseInt(idField.getText()));
                ps.setString(2, nameField.getText());
                ps.setString(3, phoneField.getText());

                ps.executeUpdate();

                new Alert(Alert.AlertType.INFORMATION,
                    "Customer Saved Successfully!").show();

                conn.close();

            } catch (SQLException | NumberFormatException ex) {

                new Alert(Alert.AlertType.ERROR,
                    "Error: " + ex.getMessage()).show();
            }
        });

        Scene scene = new Scene(grid, 500, 350);

        stageCostmer.setTitle("Cinema - Customers");
        stageCostmer.setScene(scene);
        stageCostmer.show();
    }
}
