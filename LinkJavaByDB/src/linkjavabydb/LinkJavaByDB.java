
package linkjavabydb;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Ahmed Mansour
 */
public class LinkJavaByDB {
    public static void main(String[] args) {
       
        String url = "jdbc:sqlserver://localhost:1433;databaseName=ITI;encrypt=true;trustServerCertificate=true";
        String username = "AA";
        String password = "123";
        
        
        try {
            //  loads and registers the SQLServer JDBC driver so Java can connect to the SQLServer database.
//            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

            

            Connection conn = DriverManager.getConnection(url, username, password);
            System.out.println("conect");
            conn.close();

//        } catch (ClassNotFoundException e) {
//            System.out.println(" not Driver  " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("not conect " + e.getMessage());
        }
        
    }
    
}
