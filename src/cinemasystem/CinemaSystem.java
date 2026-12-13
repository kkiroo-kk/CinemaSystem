
package cinemasystem;

// Database Imports
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
//kero george
// JavaFX Imports
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CinemaSystem extends Application {

    // Store Login Scene
    private Scene loginScene;

    // =========================================
    // Main Start Method
    // =========================================

    @Override
    public void start(Stage primaryStage) {

        // =====================================
        // Scene 1: Login
        // =====================================

        Label CINEBOOK = new Label("CINEBOOK");

        Label Welcome = new Label("Welcome Back");

        Label LoginManage = new Label("Login to manage your cinema");

        Label Username = new Label("Username");
        TextField UsernameField = new TextField();

        Label Password = new Label("Password");
        PasswordField PasswordField = new PasswordField();

        Button loginBtn = new Button(" LOGIN ");

        Label CinemaManagement = new Label("Cinema Management");

        // Create Login Grid
        GridPane LoginGrid = new GridPane();

        LoginGrid.setAlignment(Pos.CENTER);
        LoginGrid.setVgap(10);
        LoginGrid.setHgap(10);

        // Add Components
        LoginGrid.add(CINEBOOK, 1, 0, 2, 1);
        LoginGrid.add(Welcome, 1, 1, 2, 1);
        LoginGrid.add(LoginManage, 1, 2);
        LoginGrid.add(Username, 0, 3);
        LoginGrid.add(UsernameField, 0, 4, 2, 1);
        LoginGrid.add(Password, 0, 5);
        LoginGrid.add(PasswordField, 0, 6, 2, 1);
        LoginGrid.add(loginBtn, 1, 7, 2, 1);
        LoginGrid.add(CinemaManagement, 1, 8, 2, 1);

        // Login Scene
        loginScene = new Scene(LoginGrid, 600, 600);

        // =====================================
        // Login Button Action
        // =====================================

        loginBtn.setOnAction(e -> {

            // Get Username and Password
            String usernameText = UsernameField.getText();
            String passwordText = PasswordField.getText();

            // Check Empty Fields
            if (usernameText.isEmpty() || passwordText.isEmpty()) {

                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Login");
                alert.setContentText("Please enter username and password");
                alert.show();

                return;
            }

            // Connect to Database
            DBConnection db = new DBConnection();

            try (Connection con = db.connectDB()) {

                if (con == null) {
                    throw new SQLException("Could not connect to database");
                }

                // SQL Query
                String sql = "SELECT * FROM Users WHERE username = ? AND password = ?";

                // Prepare SQL Statement
                try (PreparedStatement pst = con.prepareStatement(sql)) {

                    pst.setString(1, usernameText);
                    pst.setString(2, passwordText);

                    // Execute Query
                    try (ResultSet rs = pst.executeQuery()) {

                        if (rs.next()) {

                            // Login Successful
                            Alert alert = new Alert(Alert.AlertType.INFORMATION);
                            alert.setTitle("Login");
                            alert.setContentText("Welcome to CineBook!");
                            alert.showAndWait();

                            // Open Dashboard
                            Stage stage = (Stage) loginBtn.getScene().getWindow();

                            stage.setScene(createDashboard());

                        } else {

                            // Login Failed
                            Alert alert = new Alert(Alert.AlertType.ERROR);
                            alert.setTitle("Login Error");
                            alert.setHeaderText("Login Failed");
                            alert.setContentText("Invalid Username or Password");
                            alert.show();

                        }
                    }
                }

            } catch (SQLException ex) {

                // Database Error
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Database Error");
                alert.setContentText(ex.getMessage());
                alert.show();

            }

        });

        // =====================================
        // Show Login Scene
        // =====================================

        primaryStage.setTitle("CineBook");
        primaryStage.setScene(loginScene);
        primaryStage.show();

    }

    // =========================================
    // Scene 2: Dashboard
    // =========================================

    public Scene createDashboard() {

        // Sidebar
        VBox sidebar = new VBox(20);

        sidebar.setPrefWidth(200);
        sidebar.setPadding(new Insets(25));
        sidebar.setStyle("-fx-background-color: #222222;");

        // Logo
        Label logo = new Label("CINEBOOK");

        logo.setStyle(
                "-fx-text-fill: #E50914;"
                + "-fx-font-size: 25px;"
                + "-fx-font-weight: bold;"
        );

        // Sidebar Buttons
        Button dashboardBtn = new Button("Dashboard");
        Button moviesBtn = new Button("Movies");
        Button customersBtn = new Button("Customers");
        Button bookingsBtn = new Button("Bookings");
        Button logoutBtn = new Button("Logout");

        // Add Buttons to Sidebar
        sidebar.getChildren().addAll(
                logo,
                dashboardBtn,
                moviesBtn,
                customersBtn,
                bookingsBtn,
                logoutBtn
        );

        // Main Content
        VBox content = new VBox(25);

        content.setPadding(new Insets(30));
        content.setStyle("-fx-background-color: #171717;");

        // Dashboard Title
        Label title = new Label("Dashboard");

        title.setStyle(
                "-fx-text-fill: white;"
                + "-fx-font-size: 28px;"
                + "-fx-font-weight: bold;"
        );

        // Welcome Label
        Label welcome = new Label(
                "Welcome to CineBook Management System"
        );

        welcome.setStyle(
                "-fx-text-fill: #AAAAAA;"
                + "-fx-font-size: 15px;"
        );

        // Statistics Cards
        HBox cards = new HBox(20);

        VBox moviesCard = createCard("Total Movies", "12");

        VBox customersCard = createCard("Total Customers", "25");

        VBox bookingsCard = createCard("Total Bookings", "40");

        cards.getChildren().addAll(
                moviesCard,
                customersCard,
                bookingsCard
        );

        // Quick Actions
        Label quickTitle = new Label("Quick Actions");

        quickTitle.setStyle(
                "-fx-text-fill: white;"
                + "-fx-font-size: 20px;"
        );

        Button manageMovies = new Button("Manage Movies");

        Button manageBookings = new Button("Manage Bookings");

        HBox actions = new HBox(15);

        actions.getChildren().addAll(
                manageMovies,
                manageBookings
        );

        // Add Components to Content
        content.getChildren().addAll(
                title,
                welcome,
                cards,
                quickTitle,
                actions
        );

        // Main Layout
        BorderPane root = new BorderPane();

        root.setLeft(sidebar);
        root.setCenter(content);

        root.setStyle("-fx-background-color: #171717;");

        // Logout Action
        logoutBtn.setOnAction(e -> {

            Stage stage = (Stage) logoutBtn.getScene().getWindow();

            stage.setScene(loginScene);

        });

        // Return Dashboard Scene
        return new Scene(root, 1000, 600);

    }

    // =========================================
    // Create Statistics Card
    // =========================================

    public VBox createCard(String title, String number) {

        VBox card = new VBox(15);

        Label cardTitle = new Label(title);

        Label cardNumber = new Label(number);

        cardTitle.setStyle(
                "-fx-text-fill: #AAAAAA;"
                + "-fx-font-size: 16px;"
        );

        cardNumber.setStyle(
                "-fx-text-fill: white;"
                + "-fx-font-size: 30px;"
                + "-fx-font-weight: bold;"
        );

        card.setPadding(new Insets(20));

        card.setPrefWidth(200);

        card.setStyle(
                "-fx-background-color: #292929;"
                + "-fx-background-radius: 10;"
        );

        card.getChildren().addAll(cardTitle, cardNumber);

        return card;

    }

    // =========================================
    // Main Method
    // =========================================

    public static void main(String[] args) {

        launch(args);

    }

}
