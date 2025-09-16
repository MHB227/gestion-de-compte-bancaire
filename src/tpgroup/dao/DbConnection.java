/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tpgroup.dao;


/**
 *
 * @author usr
 */
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.sql.Connection;

public class DbConnection {
    private static Connection con=null;
    
     public DbConnection() {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            try {
                this.con=DriverManager.
               getConnection("jdbc:mysql://localhost:3306/tpGroup",
                                "root","SSSS");
            } catch (SQLException ex) {
                Logger.getLogger(DbConnection.class.getName()).log(Level.SEVERE, null, ex);
            }
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(DbConnection.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public static Connection getInstance() {
        if(null==con) {
            new DbConnection();
        }
        return con;
    }
}
