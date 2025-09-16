/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tpgroup.dao;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import tpgroup.models.Operation;
import tpgroup.models.Client;
import tpgroup.models.Compte;
/**
 *
 * @author usr
 */
public class DaoOperation extends Dao <Operation>{

    public DaoOperation(Connection connect) {
        super(connect);
    }

    @Override
    public boolean create(Operation t) {
        try {
             String strSql = "INSERT INTO operation (idCompte,montant, type, dateOp)"+
                          "VALUES ('" +t.getCompte().getIdCompte()
                                             + "','"+t.getMontant() +"','"+t.getType() 
                                             +"','"+t.getDateOp() +"')";
            Statement stm = this.connect.createStatement();
            return 1 == stm.executeUpdate(strSql);
        } catch (SQLException ex) {
            Logger.getLogger(DaoOperation.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }

    @Override
    public Operation findById(int id) {
        List<Operation> lst = new ArrayList<Operation>();
        try {
            String strSql ="SELECT * FROM operation WHERE idCompte ="+id;
            Statement stm = this.connect.createStatement();
            ResultSet rst = stm.executeQuery(strSql);
            while(rst.next()) {
           lst.add( new Operation (
                   rst.getInt("idOperation"),
                   new Compte(),
                    rst.getFloat("montant"),
                   rst.getString("type"),
                   rst.getString("dateOp")      
           ));
           }  
        } catch (SQLException ex) {
            Logger.getLogger(DaoOperation.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    @Override
    public List<Operation> findAll() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean update(Operation t) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean delete(int id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public int getLastInsertedId() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    public List<Operation> findOperationByCompte(int idCompte){
         List<Operation> lst = new ArrayList<Operation>();
        try {
             String strSql = "SELECT * FROM operation WHERE idCompte = "+idCompte;
            Statement stm = this.connect.createStatement();
            ResultSet rst = stm.executeQuery(strSql);
            while(rst.next()){
                lst.add(new Operation(
                rst.getInt("idOperation"),
                new Compte(),
                rst.getFloat("montant"),
                rst.getString("type"),
                rst.getString("dateOp")
                ));
            }
        } catch (SQLException ex) {
            Logger.getLogger(DaoOperation.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lst;
    }
       public boolean updateCompteByOperation(Operation o) {
        try {
            String strSql = "UPADATE comptes set solde="+ o.getMontant() +"'"
                    +"WHERE idCompte = " + o.getCompte().getIdCompte();
            Statement stm = this.connect.createStatement();
            return 1 == stm.executeUpdate(strSql);
        } catch (SQLException ex) {
            Logger.getLogger(DaoCompte.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }
}
