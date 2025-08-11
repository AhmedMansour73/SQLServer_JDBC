
package linkjavabydb;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * test connection
 * @author Ahmed Mansour
 */
public class LinkWithTest {
     public static void main(String[] args) {
       
        String url = "jdbc:sqlserver://localhost:1433;databaseName=test;encrypt=true;trustServerCertificate=true";
        String username = "user";
        String password = "123";
          
        try {
     

            Connection conn = DriverManager.getConnection(url, username, password);
            System.out.println("conect");
            conn.close();


        } catch (SQLException e) {
            System.out.println("not conect " + e.getMessage());
        }
        
    }
    
}
