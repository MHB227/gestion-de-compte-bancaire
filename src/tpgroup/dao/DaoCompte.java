/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tpgroup.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import tpgroup.models.Client;
import tpgroup.models.Compte;
import tpgroup.models.Operation;

/**
 *
 * @author usr
 */
public class DaoCompte extends Dao <Compte> {
    public DaoCompte(Connection connect) {
        super(connect);
    }

    @Override
    public boolean create(Compte t) {
       throw new UnsupportedOperationException("Not supported yet.");   
    }

    @Override
    public Compte findById(int id) {
        Compte compteClient =  new Compte();
        try {
            String strSql = "SELECT * FROM comptes WHERE idCompte = "+id;
            Statement stm = this.connect.createStatement();
            ResultSet rst = stm.executeQuery(strSql);
            while(rst.next()){
                int idCompte =rst.getInt("idCompte");
                 return new Compte(
                        idCompte,
                        rst.getString("type"),
                        rst.getFloat("solde"),
                        rst.getInt("idClient"),
                        new DaoClient(this.connect).findById(rst.getInt("idClient")),
                         new DaoOperation(this.connect).findOperationByCompte(idCompte)
                        //new DaoOperation(this.connect).findOperationByComptet(rst.getInt("idCompte"))
                 );
              //  new DaoOperation(this.connect).findOperationByCompte(idCompte);
               //compteClient.setOperation(operationClient);
            }
        } catch (SQLException ex) {
            Logger.getLogger(DaoCompte.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    @Override
    public List<Compte> findAll() {
        /**List<Compte> compte = new ArrayList<Compte>();
        try {
            String strSql = "SELECT * FROM comptes";
            Statement stm = this.connect.createStatement();
            ResultSet rst = stm.executeQuery(strSql);
            while(rst.next()){
                compte.add(new Compte(
                rst.getInt("idCompte"),
                rst.getString("type"),
                rst.getFloat("solde"),
                new DaoClient(this.connect).findById(rst.getInt("idClient"))
                ));
            }
        } catch (SQLException ex) {
            Logger.getLogger(DaoCompte.class.getName()).log(Level.SEVERE, null, ex);
        }
        return compte;**/
          throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean update(Compte t) {
        try {
              String strSql = "UPDATE COMPTES SET type='" + t.getType() +
                "', solde='" + t.getSolde() +
                "' WHERE idCompte = " + t.getIdCompte();
            Statement stm = this.connect.createStatement();
            return 1 == stm.executeUpdate(strSql);
        } catch (SQLException ex) {
            Logger.getLogger(DaoCompte.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }

    @Override
    public boolean delete(int id) {
        try {
            String strSql = "DELETE comptes WHERE idCompte = '"+ id;
            Statement stm = this.connect.createStatement();
            ResultSet rst = stm.executeQuery(strSql);
        } catch (SQLException ex) {
            Logger.getLogger(DaoCompte.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }

    @Override
    public int getLastInsertedId() {
        throw new UnsupportedOperationException("Not supported yet.");        
// Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    public Compte findCompteByClient(int idClient){
        Compte compteClient = new Compte();
        try {
            String strSql = "SELECT * FROM comptes WHERE idClient = "+idClient;
           // String strSql = "SELECT c.*, cl.* FROM comptes c INNER JOIN clients cl ON c.idClient = cl.id";
            Statement stm = this.connect.createStatement();
            ResultSet rst = stm.executeQuery(strSql);
            while(rst.next()){
                 int idCompte =rst.getInt("idCompte");
               compteClient =  new Compte(
                   idCompte,
                   rst.getString("type"),
                   rst.getFloat("solde"),
                   rst.getInt("idClient"),
                   new Client(),
                   new ArrayList<>()
                );
               List <Operation> operationClient = new DaoOperation(this.connect).findOperationByCompte(idCompte);
               compteClient.setOperation(operationClient);
             }
        } catch (SQLException ex) {
            Logger.getLogger(DaoCompte.class.getName()).log(Level.SEVERE, null, ex);
        }
        return compteClient;
    }
    
}
