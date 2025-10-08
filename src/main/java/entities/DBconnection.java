package entities;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBconnection {


        public static Connection connectDb () {

            try {
                Class.forName("com.mysql.jdbc.Driver");

                Connection connect = DriverManager.getConnection("jdbc:mysql://localhost:3306/done", "root", "");
                return connect;

            }catch (SQLException | ClassNotFoundException e) {
                System.out.println(e.getMessage());

            }
            return null;
        }
    }

