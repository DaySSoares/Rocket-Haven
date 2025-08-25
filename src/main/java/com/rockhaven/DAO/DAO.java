/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.rockhaven.DAO;

import java.sql.SQLException;
import java.util.Collection;
import java.util.List;

/**
 *
 * @author souza
 */
public interface DAO<T> {
    public boolean inserir(T model) throws SQLException;
    public boolean remover(T model) throws SQLException;
    public boolean alterar(T model) throws SQLException;
    public T buscarID(T model) throws SQLException;
    public Collection<T> listar(String criterio) throws SQLException;
}
