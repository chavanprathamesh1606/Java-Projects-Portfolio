package myPackage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection getConnection() {

        Connection con = null;

        try {
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/academy_web_db",
                "root",
                "root"
            );

            System.out.println("Database Connected Successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return con;
    }
}