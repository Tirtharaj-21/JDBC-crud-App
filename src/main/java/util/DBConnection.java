package util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

        private static final String URL = "jdbc:postgresql://localhost:5432/Practice";
        private static final String USER = "postgres";
        private static final String PASSWORD = "root";

        public static Connection getConnection() {

            Connection con = null;

            try {
                con = DriverManager.getConnection(URL, USER, PASSWORD);
            } catch (Exception e) {
                e.printStackTrace();
            }

            return con;
        }

}
