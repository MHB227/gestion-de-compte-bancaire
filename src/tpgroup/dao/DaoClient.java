/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tpgroup.dao;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import tpgroup.models.Client;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import tpgroup.models.Compte;

/**
 *
 * @author usr
 */
public class DaoClient extends Dao<Client> {

    public DaoClient(Connection connect) {
        super(connect);
    }

    @Override
    public boolean create(Client t) {
        try {
            String strSql = "INSERT INTO clients (nom, prenom, adresse) VALUES (?, ?, ?)";
             PreparedStatement insertClientStatement = connect.prepareStatement(strSql, Statement.RETURN_GENERATED_KEYS);
            insertClientStatement.setString(1, t.getNom());
            insertClientStatement.setString(2, t.getPrenom());
            insertClientStatement.setString(3, t.getAdresse());
            int rowsAffected = insertClientStatement.executeUpdate();
           int clientId = -1;
           
            if (rowsAffected == 1) {
                    ResultSet generatedKeys = insertClientStatement.getGeneratedKeys();
                    if (generatedKeys.next()) {
                        // Récupérer l'ID généré
                        clientId = generatedKeys.getInt(1);
                        
                        if (clientId != -1) {
                            String insertCompteQuery = "INSERT INTO comptes (type, solde, idClient) VALUES (?, ?, ?)";
                            PreparedStatement insertCompteStatement = connect.prepareStatement(insertCompteQuery);
                            insertCompteStatement.setString(1, t.getCompte().getType());
                            insertCompteStatement.setFloat(2, 0);
                            insertCompteStatement.setInt(3, clientId); 
                            insertCompteStatement.executeUpdate();
                            System.out.println("Insertion réussie dans les tables client et compte.");
                        } else {
                            System.out.println("Erreur lors de la récupération de l'identifiant du client.");
                        }
                        return true;
                        
                    } else {
                        System.out.println("Erreur! ID non généré.");
                        return false;
                    }
               } else {
                    System.out.println("Erreur d'insertion");
                    return false;
                }
        } catch (SQLException ex) {
            Logger.getLogger(DaoClient.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }

    @Override
    public Client findById(int id) {
        try {
            String strSql =  "SELECT * FROM clients WHERE id = "+id;
            Statement stm = this.connect.createStatement();
            ResultSet rst = stm.executeQuery(strSql);
            while (rst.next()){
                return new Client(rst.getInt("id"),
                        rst.getString("nom"),
                        rst.getString("prenom"),
                        rst.getString("adresse"),
                        new DaoCompte(this.connect).findById(rst.getInt("id"))
                );
            }
        } catch (SQLException ex) {
            Logger.getLogger(DaoClient.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    @Override
  public List<Client> findAll() {
    List<Client> clients = new ArrayList<>();
    try {
        String strSql = "SELECT * FROM clients";
        Statement stm = this.connect.createStatement();
        ResultSet rst = stm.executeQuery(strSql);
        while (rst.next()) {
            int clientId = rst.getInt("id");
            Client client = new Client(
                clientId,
                rst.getString("nom"),
                rst.getString("prenom"),
                rst.getString("adresse"),
                 new Compte()
            );
            // Récupérer le compte associé à ce client
            Compte compteClient = new DaoCompte(this.connect).findCompteByClient(clientId);
            client.setCompte(compteClient); 
            clients.add(client);
        }
    } catch (SQLException ex) {
        Logger.getLogger(DaoClient.class.getName()).log(Level.SEVERE, null, ex);
    }
    return clients;
}

    @Override
  public boolean update(Client t) {
    try {
        // Mettre à jour les informations du client
        String strSqlClient = "UPDATE clients " +
                              "SET nom = ?, prenom = ?, adresse = ? " +
                              "WHERE id = ?";
        PreparedStatement pstmtClient = connect.prepareStatement(strSqlClient);
        pstmtClient.setString(1, t.getNom());
        pstmtClient.setString(2, t.getPrenom());
        pstmtClient.setString(3, t.getAdresse());
        pstmtClient.setInt(4, t.getId());
        int rowsAffectedClient = pstmtClient.executeUpdate();

        // Mettre à jour les informations du compte associé au client
        String strSqlCompte = "UPDATE comptes " +
                              "SET type = ?, solde = ? " +
                              "WHERE idClient = ?";
        PreparedStatement pstmtCompte = connect.prepareStatement(strSqlCompte);
        pstmtCompte.setString(1, t.getCompte().getType());
        pstmtCompte.setFloat(2, t.getCompte().getSolde());
        pstmtCompte.setInt(3, t.getId()); 
        int rowsAffectedCompte = pstmtCompte.executeUpdate();

        // Retourne vrai si au moins une des mises à jour a réussi
        return rowsAffectedClient > 0 || rowsAffectedCompte > 0;
    } catch (SQLException ex) {
        Logger.getLogger(DaoClient.class.getName()).log(Level.SEVERE, null, ex);
    }
    return false;
}

    @Override
    public boolean delete(int id) {
        try {
            Statement stm  = this.connect.createStatement();
            String strSql1 = "DELETE FROM operation WHERE idCompte IN (SELECT idCompte FROM comptes WHERE idClient ='"+id+"' )";
            int strOperation = stm.executeUpdate(strSql1);
            
            String strSql2 = "DELETE FROM comptes WHERE  idClient = "+id;
            int strCompte = stm.executeUpdate(strSql2);
            
            String strSql3 = "DELETE FROM clients WHERE  id = "+id;
            int strClient = stm.executeUpdate(strSql3);
            return strOperation == 1 || strCompte == 1 || strClient  == 1;
        } catch (SQLException ex) {
            Logger.getLogger(DaoClient.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }
    
    public int getLastInsertedId() {
        int lastInsertedId = -1;
        try {
            String strSql = "SELECT LAST_INSERT_ID() as last_id";
            Statement stm =  this.connect.createStatement();
            ResultSet rst = stm.executeQuery(strSql);
             if (rst.next()) {
            lastInsertedId = rst.getInt("last_id");
        }
        } catch (SQLException ex) {
            Logger.getLogger(DaoClient.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lastInsertedId;
    }
}
