/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tpgroup.dao;

import java.sql.Connection;
import java.util.List;

/**
 *
 * @author usr
 */
public  abstract class Dao <T> {
    protected Connection connect = null;
    public Dao(Connection connect){
        this.connect = connect;
    }
    public abstract boolean create(T t);
    public abstract T findById(int id);
    public abstract List<T> findAll();
    public abstract boolean update(T t);
    public abstract boolean delete(int id);
    public abstract int getLastInsertedId();
}
