/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tpgroup.models;

/**
 *
 * @author usr
 */
public class Operation {
    private int idOperation;
    private Compte compte;
    private float montant;
    private String type;
    private String dateOp;
   
    public int getIdOperation() {
        return idOperation;
    }

    public void setIdOperation(int idOperation) {
        this.idOperation = idOperation;
    }

    public Compte getCompte() {
        return compte;
    }

    public void setCompte(Compte compte) {
        this.compte = compte;
    }

    public float getMontant() {
        return montant;
    }

    public void setMontant(float montant) {
        this.montant = montant;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDateOp() {
        return dateOp;
    }

    public void setDateOp(String dateOp) {
        this.dateOp = dateOp;
    }

    public Operation() {
    }

    public Operation(int  idOperation, Compte compte, float montant, String type, String dateOp) {
        this.idOperation = idOperation;
        this.compte = compte;
        this.montant = montant;
        this.type = type;
        this.dateOp = dateOp;
    }
    
}
