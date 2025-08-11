
package javaapplication3;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.util.logging.Level;
import java.util.logging.Logger;

/// all this package in import java.sql.*;

/**
 *
 * @author Ahmed Mansour
 */
public class JavaApplication3 {
    public static void main(String[] args) {
        
        

        // step 1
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
            // step 3
//            Statement stet =conn.createStatement();
            stet = conn.prepareStatement(query1);
            stet.setInt(1, 7);
            //step 4
            rs = stet.executeQuery();
//            System.out.println(rs);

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
                Logger.getLogger(JavaApplication3.class.getName()).log(Level.SEVERE, null, ex);
            }
        }finally
        {
            try {
                ///  clean up
                rs.close();
                stet.close();
                conn.close();
            } catch (SQLException ex) {
                Logger.getLogger(JavaApplication3.class.getName()).log(Level.SEVERE, null, ex);
            }
            
        }
        
    }

    
    
}
