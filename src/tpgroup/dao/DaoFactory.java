/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tpgroup.dao;

/**
 *
 * @author usr
 */
import java.sql.Connection;

public class DaoFactory {
    private static final Connection con = DbConnection.getInstance();
    
    public static Dao getDaoClient(){
        return new DaoClient(con);
    }
    public static Dao getDaoCompte(){
        return new DaoCompte(con);
    }
    public static Dao getDaoOperation(){
        return new DaoOperation(con);
    }
}
