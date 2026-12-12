
package DBconnection;

import java.sql.Connection;
import java.sql.DriverManager;

public class SQLconnection {

    static Connection con;

    public static Connection getconnection() {
        try {
            Class.forName("com.mysql.jdbc.Driver");

            String user = System.getenv("DB_USER");
            String password = System.getenv("DB_PASSWORD");

            if (user == null || password == null) {
                throw new IllegalStateException(
                    "Database environment variables are missing."
                );
            }

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/prea",
                user,
                password
            );

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}
