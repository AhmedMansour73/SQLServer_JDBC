
package linkjavabydb;

import java.sql.Statement;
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
public class Update {
     public static void main(String[] args) {
        
  
        String url = "jdbc:sqlserver://localhost:1433;databaseName=ITI;encrypt=true;trustServerCertificate=true";
        String username = "AA";
        String password = "123";
        String query ="select * from Student"; // use with   Statement stet =conn.createStatement();
        String query1 ="select * from Student where St_Id<? "; // use with PreparedStatement
        String Query2 ="Update Student set St_Age=88 where St_Id=3";
        String Query3 ="Update Student set St_Age=? where St_Id=?";
        Connection conn = null;
        PreparedStatement stet =null;
          Statement stet1 =null;
        ResultSet rs =null;
        try {
            conn = DriverManager.getConnection(url, username, password);
            
            conn.setAutoCommit(false);

            // Update by statement
           stet1 =conn.createStatement();
           stet1.executeUpdate(Query2);
           //-----------------------
           
           // Update by prepareStatement
           stet = conn.prepareStatement(Query3);
            stet.setInt(1, 77);
           stet.setInt(2, 4);
           stet.executeUpdate();
           /// -----------------
           ///
           ///execute by prepareStatement
            stet = conn.prepareStatement(query1);
            stet.setInt(1, 7);
            rs = stet.executeQuery();
            // ----------------------------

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
        }finally
        {
            try {
                ///  clean up
                rs.close();
                stet.close();
                stet1.close();
                conn.close();
            } catch (SQLException ex) {
                Logger.getLogger(LinkWithITIAndMakSelect.class.getName()).log(Level.SEVERE, null, ex);
            }
            
        }
    
}
}
