
package cinemasystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // Database Connection
    public Connection connectDB() {

        Connection con = null;

        try {

            String url = "jdbc:mysql://localhost:3306/cinebook";

            con = DriverManager.getConnection(url, "root", "");

            System.out.println("Database Connected Successfully!");

        } catch (SQLException e) {

            System.out.println(e.getMessage());

        }

        return con;
    }
}
