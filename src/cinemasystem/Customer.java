/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package CinemaSystem;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 *
 * @author HP
 */
public class Cinema extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        Button btn = new Button();
        btn.setText("Say 'Hello World'");
        btn.setOnAction(new EventHandler<ActionEvent>() {
            
            @Override
            public void handle(ActionEvent event) {
                System.out.println("Hello World!");
            }
        });
        
        StackPane root = new StackPane();
        root.getChildren().add(btn);
        
        Scene scene = new Scene(root, 300, 250);
        
        primaryStage.setTitle("Hello World!");
        primaryStage.setScene(scene);
        primaryStage.show();
    }


     saveButton.setOnAction(e -> {

            String sql = "INSERT INTO Customers (id, name, phone) VALUES (?, ?, ?)";

            try {
                Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/cinebook",// ركز هنا +++
                    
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
    public static void main(String[] args) {
        launch(args);
    }
    
}
