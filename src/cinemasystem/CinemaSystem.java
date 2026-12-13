package cinemasystem;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CinemaSystem extends Application {

    private Stage stage;
    private Scene loginScene;

    // Database Connection
    private Connection con = new DBConnection().connectDB();

    @Override
    public void start(Stage primaryStage) {

        stage = primaryStage;

        // Scene 1: Login
        Label CINEBOOK = new Label("CINEBOOK");
        Label Welcome = new Label("Welcome Back");
        Label LoginManage = new Label("Login to manage your cinema");
        Label Username = new Label("Username");
        TextField UsernameField = new TextField();
        UsernameField.setPromptText("Enter your username");
        Label Password = new Label("Password");
        PasswordField PasswordField = new PasswordField();
        PasswordField.setPromptText("Enter your password");
        Button loginBtn = new Button("LOGIN");
        Label CinemaManagement = new Label("Cinema Management");

        CINEBOOK.getStyleClass().add("brand");
        Welcome.getStyleClass().add("heading");

        GridPane LoginGrid = new GridPane();
        LoginGrid.setAlignment(Pos.CENTER);
        LoginGrid.setVgap(10);

        LoginGrid.add(CINEBOOK, 0, 0);
        LoginGrid.add(Welcome, 0, 1);
        LoginGrid.add(LoginManage, 0, 2);
        LoginGrid.add(Username, 0, 3);
        LoginGrid.add(UsernameField, 0, 4);
        LoginGrid.add(Password, 0, 5);
        LoginGrid.add(PasswordField, 0, 6);
        LoginGrid.add(loginBtn, 0, 7);
        LoginGrid.add(CinemaManagement, 0, 8);

        loginScene = new Scene(LoginGrid, 1000, 600);
        addStyle(loginScene);

        // Login Button Action
        loginBtn.setOnAction(e -> {
            try {
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM Users WHERE username='"
                        + UsernameField.getText() + "' AND password='"
                        + PasswordField.getText() + "'");

                if (rs.next()) {
                    stage.setScene(createDashboard());
                } else {
                    showMessage("Invalid Username or Password");
                }
            } catch (Exception ex) {
                showMessage(ex.getMessage());
            }
        });

        primaryStage.setTitle("CineBook");
        primaryStage.setScene(loginScene);
        primaryStage.show();
    }

    // Sidebar + Content (used by all screens)
    public Scene createPage(VBox content) {

        VBox sidebar = new VBox(20);
        sidebar.setPrefWidth(200);
        sidebar.setPadding(new Insets(25));
        sidebar.getStyleClass().add("sidebar");

        Label logo = new Label("CINEBOOK");
        logo.getStyleClass().add("brand");

        Button dashboardBtn = new Button("Dashboard");
        Button moviesBtn = new Button("Movies");
        Button customersBtn = new Button("Customers");
        Button bookingsBtn = new Button("Bookings");
        Button logoutBtn = new Button("Logout");

        dashboardBtn.setOnAction(e -> stage.setScene(createDashboard()));
        moviesBtn.setOnAction(e -> stage.setScene(createMovies()));
        customersBtn.setOnAction(e -> showMessage("Not added yet"));
        bookingsBtn.setOnAction(e -> showMessage("Not added yet"));
        logoutBtn.setOnAction(e -> stage.setScene(loginScene));

        sidebar.getChildren().addAll(logo, dashboardBtn, moviesBtn,
                customersBtn, bookingsBtn, logoutBtn);

        content.setPadding(new Insets(30));

        BorderPane root = new BorderPane();
        root.setLeft(sidebar);
        root.setCenter(content);

        Scene scene = new Scene(root, 1000, 600);
        addStyle(scene);
        return scene;
    }

    // Scene 2: Dashboard
    public Scene createDashboard() {

        Label title = new Label("Dashboard");
        title.getStyleClass().add("heading");
        Label welcome = new Label("Welcome to CineBook Management System");

        HBox cards = new HBox(20);
        cards.getChildren().addAll(
                createCard("Total Movies", count("Movies")),
                createCard("Total Customers", count("Customers")),
                createCard("Total Bookings", count("Bookings")));

        Label quickTitle = new Label("Quick Actions");
        quickTitle.getStyleClass().add("heading");

        Button manageMovies = new Button("Manage Movies");
        Button manageBookings = new Button("Manage Bookings");
        manageMovies.setOnAction(e -> stage.setScene(createMovies()));
        manageBookings.setOnAction(e -> showMessage("Not added yet"));

        HBox actions = new HBox(15);
        actions.getChildren().addAll(manageMovies, manageBookings);

        VBox content = new VBox(25);
        content.getChildren().addAll(title, welcome, cards, quickTitle, actions);

        return createPage(content);
    }

    // Scene 3: Movies
    public Scene createMovies() {

        Label title = new Label("Movies Management");
        title.getStyleClass().add("heading");

        TableView<Movie> table = new TableView<>();

        TableColumn<Movie, Integer> idColumn = new TableColumn<>("Movie ID");
        TableColumn<Movie, String> nameColumn = new TableColumn<>("Movie Name");
        TableColumn<Movie, String> genreColumn = new TableColumn<>("Genre");
        TableColumn<Movie, Double> priceColumn = new TableColumn<>("Price");

        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        genreColumn.setCellValueFactory(new PropertyValueFactory<>("genre"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));

        table.getColumns().add(idColumn);
        table.getColumns().add(nameColumn);
        table.getColumns().add(genreColumn);
        table.getColumns().add(priceColumn);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        loadMovies(table);

        Button addBtn = new Button("Add Movie");
        Button deleteBtn = new Button("Delete Movie");
        Button refreshBtn = new Button("Refresh");

        addBtn.setOnAction(e -> stage.setScene(createAddMovie()));
        refreshBtn.setOnAction(e -> loadMovies(table));
        deleteBtn.setOnAction(e -> {
            Movie movie = table.getSelectionModel().getSelectedItem();
            if (movie == null) {
                showMessage("Select a movie first");
                return;
            }
            try {
                con.createStatement().executeUpdate(
                        "DELETE FROM Movies WHERE id=" + movie.getId());
                loadMovies(table);
            } catch (Exception ex) {
                showMessage(ex.getMessage());
            }
        });

        HBox buttons = new HBox(15);
        buttons.getChildren().addAll(addBtn, deleteBtn, refreshBtn);

        VBox content = new VBox(20);
        content.getChildren().addAll(title, table, buttons);

        return createPage(content);
    }

    // Scene 4: Add Movie
    public Scene createAddMovie() {

        Label title = new Label("Add Movie");
        title.getStyleClass().add("heading");

        TextField nameField = new TextField();
        nameField.setPromptText("Movie Name");
        TextField genreField = new TextField();
        genreField.setPromptText("Genre");
        TextField priceField = new TextField();
        priceField.setPromptText("Price");

        Button saveBtn = new Button("Save");
        Button backBtn = new Button("Back");

        backBtn.setOnAction(e -> stage.setScene(createMovies()));
        saveBtn.setOnAction(e -> {
            if (nameField.getText().isEmpty() || genreField.getText().isEmpty()
                    || priceField.getText().isEmpty()) {
                showMessage("Please fill all fields");
                return;
            }
            try {
                con.createStatement().executeUpdate(
                        "INSERT INTO Movies (name, genre, price) VALUES ('"
                        + nameField.getText() + "', '" + genreField.getText() + "', "
                        + priceField.getText() + ")");
                stage.setScene(createMovies());
            } catch (Exception ex) {
                showMessage("Please check your data");
            }
        });

        HBox buttons = new HBox(15);
        buttons.getChildren().addAll(saveBtn, backBtn);

        VBox content = new VBox(15);
        content.getChildren().addAll(title, nameField, genreField, priceField, buttons);

        return createPage(content);
    }

    // Get movies from database
    public void loadMovies(TableView<Movie> table) {
        table.getItems().clear();
        try {
            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM Movies");
            while (rs.next()) {
                table.getItems().add(new Movie(rs.getInt("id"), rs.getString("name"),
                        rs.getString("genre"), rs.getDouble("price")));
            }
        } catch (Exception ex) {
            showMessage(ex.getMessage());
        }
    }

    // Count rows in a table
    public String count(String tableName) {
        try {
            ResultSet rs = con.createStatement()
                    .executeQuery("SELECT COUNT(*) FROM " + tableName);
            rs.next();
            return rs.getString(1);
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            return "0";
        }
    }

    public VBox createCard(String title, String number) {
        VBox card = new VBox(15);
        Label cardTitle = new Label(title);
        Label cardNumber = new Label(number);
        card.getStyleClass().add("card");
        cardNumber.getStyleClass().add("card-number");
        card.setPadding(new Insets(20));
        card.setPrefWidth(200);
        card.getChildren().addAll(cardTitle, cardNumber);
        return card;
    }

    public void showMessage(String text) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(text);
        alert.showAndWait();
    }

    public void addStyle(Scene scene) {
        scene.getStylesheets().add(
                getClass().getResource("/cinemasystem/style.css").toExternalForm());
    }

    public static void main(String[] args) {
        launch(args);
    }
}