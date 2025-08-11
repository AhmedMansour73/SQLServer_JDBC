
package linkjavabydb;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;


/**
 *
 * @author Ahmed Mansour
 */
public class LinkWithITIAndMakSelect {
    public static void main(String[] args) {
        
        
        
         String url = "jdbc:sqlserver://localhost:1433;databaseName=ITI;encrypt=true;trustServerCertificate=true";
        String username = "AA";
        String password = "123";
        String query ="select * from Student"; // use with   Statement stet =conn.createStatement();
        String query1 ="select * from Student where St_Id<?"; // use with PreparedStatement
        
        Connection conn = null;
        PreparedStatement stet =null;
        ResultSet rs =null;
        try {
           // step 2
            conn = DriverManager.getConnection(url, username, password);
            conn.setAutoCommit(false); 
            /// to make transaction  I pause the commit until I make sure that the whole set of operations I want to perform completes successfully together.
            
            // step 3
//            Statement stet =conn.createStatement();
            stet = conn.prepareStatement(query1);
            stet.setInt(1, 7);
            //step 4
            rs = stet.executeQuery();


            while(rs.next())
            {
                int studentID = rs.getInt("St_ID");
                String studentName =rs.getString("St_Fname");
                String studentName2 =rs.getString("St_Lname");
                String studentAddress =rs.getString("St_Address");
                int studentAge =rs.getInt("St_Age");
                int studentDept =rs.getInt("Dept_Id");
                int studentSuper =rs.getInt("St_super");
                System.out.println("Student ID=" + studentID +", Name=" + studentName+
                        " "+studentName2 + ", address="+studentAddress
                +", age="+studentAge+", Department="+studentDept+", super="+studentSuper+"\n");
            }
            
            conn.commit();
        
            
            
        } catch (SQLException e) {
            System.out.println("not conect " + e.getMessage());
             try {
                 conn.rollback();
             } catch (SQLException ex) {
                 Logger.getLogger(LinkWithITIAndMakSelect.class.getName()).log(Level.SEVERE, null, ex);
             }
        }
        // The best place to close the connection to ensure it’s closed even if an error occurs is in a finally block or
        // by using try-with-resources, which automatically closes the connection after the try block finishes.
        finally  {
            try {
                ///  clean up
                rs.close();
                stet.close();
                conn.close();
            } catch (SQLException ex) {
               
            }
            
        }
        
        
        
    }
    
}
