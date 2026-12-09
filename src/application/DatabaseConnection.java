package application;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String HOST = "gateway01.eu-central-1.prod.aws.tidbcloud.com";
    private static final String DATABASE = "test";
    private static final String USER = "39GixELsWBEdzaw.root";
    private static final String PASSWORD = "oG3MNP3RsP3tkMD3";

    private static final String URL =
        "jdbc:mysql://" + HOST + ":4000/" + DATABASE
        + "?sslMode=VERIFY_IDENTITY";

    public static Connection getConnection() throws SQLException {

        return DriverManager.getConnection(
            URL, USER, PASSWORD
        );
    }
}