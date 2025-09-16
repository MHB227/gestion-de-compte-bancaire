/*s
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tpgroup.models;

import java.util.List;

/**
 *
 * @author usr
 */
public class Compte {
    private int idCompte;
    private String type;
    private float solde;
    private int idClient;
    private Client client;
    private List <Operation> operation;

    public int getIdCompte() {
        return idCompte;
    }

    public void setIdCompte(int idCompte) {
        this.idCompte = idCompte;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public float getSolde() {
        return solde;
    }

    public void setSolde(float solde) {
        this.solde = solde;
    }

    public int getIdClient() {
        return idClient;
    }

    public void setClient(int idClient) {
        this.idClient = idClient;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public List<Operation> getOperation() {
        return operation;
    }

    public void setOperation(List<Operation> operation) {
        this.operation = operation;
    }

    public Compte() {
    }

    public Compte(int idCompte, String type, float solde, int idClient, Client client, List<Operation> operation) {
        this.idCompte = idCompte;
        this.type = type;
        this.solde = solde;
        this.idClient = idClient;
        this.client = client;
        this.operation = operation;
    }
    
}
