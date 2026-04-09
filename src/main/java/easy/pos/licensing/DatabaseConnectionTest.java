package easy.pos.licensing;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 * Database Connection Test for TiDB Cloud
 * Run this class to verify database connectivity
 * 
 * @author Selrom Software
 */
public class DatabaseConnectionTest {
	

	  private static final String url = "jdbc:mysql://gateway01.ap-southeast-1.prod.aws.tidbcloud.com:4000/defaultdb?createDatabaseIfNotExist=true";
      private static final String user = "3gKZsiyCbqqdp7s.root";
      private static final String pass = "VMfO8TllTQoc6Llw";
   

    public static void main(String[] args) {
        System.out.println("=== POS Licensing Database Connection Test ===");
        System.out.println();
        
        try {
            System.out.println("Testing connection to TiDB Cloud database...");
            
 
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            System.out.print(" Driver loaded ");
            
            Connection c= DriverManager.getConnection(url,user,pass);
                System.out.print("Connection Done ");
            
            


        } catch (Exception e) {
            System.out.println("✗ ERROR: " + e.getMessage());
            e.printStackTrace();
        }

        System.out.println();
        System.out.println("Test completed.");
    }
}