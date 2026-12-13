// ده اللي موجود فيه الحجوزات اللي اولريدي اتحجزت 



package CinemaSystem;

// استدعاء مكتبات الداتابيز
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

// استدعاء مكتبات JavaFX
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Bookings {

    // هنا بنعمل جدول لتخزين الحجوزات اللي جاية من الداتابيز
    TableView<ObservableList<String>> table = new TableView<>();

    // هنا بنعمل قائمة للحجوزات
    ObservableList<ObservableList<String>> data =
            FXCollections.observableArrayList();

    public void show(Stage BookingsStage) {

        // هنا بنعمل شكل الصفحة باستخدام GridPane
        GridPane Bookings = new GridPane();

        Bookings.setAlignment(Pos.CENTER);
        Bookings.setPadding(new Insets(20));
        Bookings.setHgap(10);
        Bookings.setVgap(15);

        // عنوان الصفحة
        Label title = new Label("All Bookings");

        // هنا بنعمل أعمدة الجدول
        String[] columns = {
            "Booking ID",
            "Customer ID",
            "Movie ID",
            "Tickets",
            "Show Date",
            "Show Time",
            "Total Price"
        };

        // هنا بنضيف الأعمدة للجدول
        for (int i = 0; i < columns.length; i++) {

            final int index = i;

            TableColumn<ObservableList<String>, String> col =
                    new TableColumn<>(columns[i]);

            col.setCellValueFactory(cell ->
                    new javafx.beans.property.SimpleStringProperty(
                            cell.getValue().get(index)
                    ));

            table.getColumns().add(col);
        }

        // هنا بنعمل زرار حذف الحجز
        Button deleteButton = new Button("Delete Booking");

        // هنا بنعمل زرار تحديث الجدول
        Button refreshButton = new Button("Refresh");

        // هنا بنضيف العناصر للصفحة
        Bookings.add(title, 0, 0, 2, 1);
        Bookings.add(table, 0, 1, 2, 1);
        Bookings.add(deleteButton, 0, 2);
        Bookings.add(refreshButton, 1, 2);

        // هنا بنعرض الحجوزات أول ما الصفحة تفتح
        loadBookings();

        // هنا بنحدد اللي يحصل لما نضغط Refresh
        refreshButton.setOnAction(e -> loadBookings());

        // هنا بنحدد اللي يحصل لما نضغط Delete
        deleteButton.setOnAction(e -> {

            // هنا بنجيب الحجز اللي المستخدم اختاره
            ObservableList<String> selected =
                    table.getSelectionModel().getSelectedItem();

            if (selected == null) {

                new Alert(Alert.AlertType.WARNING,
                        "Please select a booking first!").show();

                return;
            }

            // هنا بناخد رقم الحجز
            int id = Integer.parseInt(selected.get(0));

            // هنا بنحذف الحجز من الداتابيز
            String sql = "DELETE FROM Bookings WHERE id = ?";

            try (Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/cinebook",
                    "root",
                    "");
                 PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, id);
                ps.executeUpdate();

                new Alert(Alert.AlertType.INFORMATION,
                        "Booking Deleted Successfully!").show();

                // هنا بنحدث الجدول بعد الحذف
                loadBookings();

            } catch (Exception ex) {

                new Alert(Alert.AlertType.ERROR,
                        ex.getMessage()).show();
            }
        });

        // هنا بنجهز المشهد ونظهر الصفحة
        Scene scene = new Scene(Bookings, 800, 500);

        BookingsStage.setTitle("Cinema - Bookings");
        BookingsStage.setScene(scene);
        BookingsStage.show();
    }

    // هنا بنجيب الحجوزات من الداتابيز ونحطها في الجدول
    public void loadBookings() {

        data.clear();

        String sql = "SELECT id, customer_id, movie_id, tickets, "
                   + "show_date, show_time, total_price FROM Bookings";

        try (Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/cinema_db",
                "root",
                "");
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            // هنا بنلف على كل الحجوزات ونضيفها للجدول
            while (rs.next()) {

                ObservableList<String> row =
                        FXCollections.observableArrayList();
//لووب  هنا مهمة
                for (int i = 1; i <= 7; i++) {
                    row.add(rs.getString(i));
                }

                data.add(row);
            }

            // هنا بنعرض البيانات داخل الجدول
            table.setItems(data);
            
            
            
            //Ai
//==============================================
        } catch (Exception ex) {
//==============================================
            new Alert(Alert.AlertType.ERROR,
                    ex.getMessage()).show();
        }
    }
}
