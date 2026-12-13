
package CinemaSystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Booking {
// stage Booking 
    public void show(Stage BookingStage) {

        GridPane BookingGrid = new GridPane();
// Booking grid عشان منتلغبطش
        BookingGrid.setAlignment(Pos.CENTER);
        BookingGrid.setPadding(new Insets(20));
        BookingGrid.setHgap(10);
        BookingGrid.setVgap(15);

        Label title = new Label("New Booking");

        Label customerLabel = new Label("Customer ID:");
        TextField customerField = new TextField();

        Label movieLabel = new Label("Movie ID:");
        TextField movieField = new TextField();

        Label ticketsLabel = new Label("Tickets:");
        TextField ticketsField = new TextField();

        Label dateLabel = new Label("Show Date:");
        TextField dateField = new TextField();

        Label timeLabel = new Label("Show Time:");
        TextField timeField = new TextField();

        Label priceLabel = new Label("Total Price:");
        TextField priceField = new TextField();

        Button saveButton = new Button("Save Booking");
        Button clearButton = new Button("Clear");

        BookingGrid.add(title, 0, 0, 2, 1);

        BookingGrid.add(customerLabel, 0, 1);
        BookingGrid.add(customerField, 1, 1);

        BookingGrid.add(movieLabel, 0, 2);
        BookingGrid.add(movieField, 1, 2);

        BookingGrid.add(ticketsLabel, 0, 3);
        BookingGrid.add(ticketsField, 1, 3);

        BookingGrid.add(dateLabel, 0, 4);
        BookingGrid.add(dateField, 1, 4);

        BookingGrid.add(timeLabel, 0, 5);
        BookingGrid.add(timeField, 1, 5);

        BookingGrid.add(priceLabel, 0, 6);
        BookingGrid.add(priceField, 1, 6);

        BookingGrid.add(saveButton, 0, 7);
        BookingGrid.add(clearButton, 1, 7);

        saveButton.setOnAction(e -> {

            String sql = "INSERT INTO Bookings "
                    + "(customer_id, movie_id, tickets, show_date, show_time, total_price) "
                    + "VALUES (?, ?, ?, ?, ?, ?)";

            try (Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/cinebook", "root", "");
                 PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, Integer.parseInt(customerField.getText()));
                ps.setInt(2, Integer.parseInt(movieField.getText()));
                ps.setInt(3, Integer.parseInt(ticketsField.getText()));
                ps.setDate(4, java.sql.Date.valueOf(dateField.getText()));
                ps.setTime(5, java.sql.Time.valueOf(timeField.getText()));
                ps.setDouble(6, Double.parseDouble(priceField.getText()));

                ps.executeUpdate();

                new Alert(Alert.AlertType.INFORMATION,
                        "Booking Saved Successfully!").show();

            } catch (Exception ex) {
                new Alert(Alert.AlertType.ERROR,
                        "Error: " + ex.getMessage()).show();
            }
        });

        clearButton.setOnAction(e -> {
            customerField.clear();
            movieField.clear();
            ticketsField.clear();
            dateField.clear();
            timeField.clear();
            priceField.clear();
        });

        Scene scene = new Scene(BookingGrid, 500, 450);

        BookingStage.setTitle("Cinema - New Booking");
        BookingStage.setScene(scene);
        BookingStage.show();
    }
}
