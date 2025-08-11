
package javaapplication3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Ahmed Mansour
 */
public class Delete {
    
     public static void main(String[] args) {
        
        String URL = "jdbc:sqlserver://localhost:1433;databaseName=test;encrypt=true;trustServerCertificate=true";
        String USERNAME="user";
        String PASSWORD = "123";
        
        String query="delete from Work\n" +
                        "where EMPSSN = 9 and PROJnum = 80";
        String query1 ="select * from Work";
        
        
        Connection con =null;
        Statement stat =null;
        PreparedStatement prepstat =null;
        ResultSet rs =null;
        
        try {
            
            con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            
            con.setAutoCommit(false);
            
            stat = con.createStatement();
            stat.executeUpdate(query);
            
            prepstat= con.prepareStatement(query1);
            rs = prepstat.executeQuery();
            
            while(rs.next())
            {
                int employeeID = rs.getInt("EMPSSN");
                int projectNumber =rs.getInt("PROJnum");
                int workHours =rs.getInt("Hours");
                
                System.out.println("Employee ID=" + employeeID+ ", Project number=" + projectNumber+
                        ", Work hours="+workHours+"\n");
            }
            
            
            con.commit();
            
            
        } catch (Exception e) {
            System.out.println("not conect " + e.getMessage());
            try {
                con.rollback();
            } catch (SQLException ex) {
                
            }
        }finally
        {
            try {
                ///  clean up
                rs.close();
                stat.close();
                prepstat.close();
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(JavaApplication3.class.getName()).log(Level.SEVERE, null, ex);
            }
        
        
        
    }
    
    }
    
}
