package geneticSequenceTracker.connection;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.DriverManager;
public class ConnectionFactory {
    private static final String username = "root";
    private static final String password = "";
    private static final String url="jdbc:mysql://localhost:3306/genetic_sequencedb";
    private static final String driver_class_name="com.mysql.cj.jdbc.Driver";
    
    public static Connection getConnection()throws SQLException,ClassNotFoundException{
        Class.forName(driver_class_name);
        return DriverManager.getConnection(url,username,password);
    }
    public static void main(String args[]) throws SQLException,ClassNotFoundException{
        Connection connection = ConnectionFactory.getConnection();
        System.out.println(connection);
    }
    
}
