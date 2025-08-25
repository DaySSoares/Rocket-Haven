/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.rockhaven.DAO;

import com.rockhaven.model.Evento;
import com.rockhaven.persistencia.Banco;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 *
 * @author souza
 */
public class EventoDAO implements DAO <Evento>{
    
    //para conter os comandos DML
    private PreparedStatement pst; //pacote java.sql
    //para conter os dados vindos do BD
    private ResultSet rs; //pacote java.sql
    
    public List<Evento> listarTodos(){
        List<Evento> lista = new ArrayList<>();
        
         String sql = "select idEvento, data, atracao, qtdPessoasEsperadas, valorEntrada, hora, tempoShow from Eventos";
         
         try {
            Banco.conectar();
            Connection conn = Banco.obterConexao();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
             
            while(rs.next()){
                Evento e = new Evento();
                e.setIdEvento(rs.getInt("idEvento"));
                e.setData(rs.getDate("data").toLocalDate());
                e.setAtracao(rs.getString("atracao"));
                e.setQtdPessoasEsperadas(rs.getInt("qtdPessoasEsperadas"));
                e.setValorEntrada(rs.getDouble("valorEntrada"));
                e.setHora(rs.getTime("hora").toLocalTime());
                e.setTempoShow(rs.getTime("tempoShow").toLocalTime());
                lista.add(e);
            }
            
            rs.close();
            stmt.close();
            Banco.desconectar();
 
         } catch( SQLException ex) {
             ex.printStackTrace();
         }
        
        return lista;
    }
    
    public List<Evento> listarEventosParaGrafico(){
        List<Evento> lista = new ArrayList<>();
        
         String sql = "select idEvento, atracao, qtdPessoasEsperadas, ingressosVendidos from Eventos order by qtdPessoasEsperadas desc limit 3";
         
         try {
            Banco.conectar();
            Connection conn = Banco.obterConexao();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
             
            while(rs.next()){
                Evento e = new Evento();
                e.setIdEvento(rs.getInt("idEvento"));
                e.setAtracao(rs.getString("atracao"));
                e.setQtdPessoasEsperadas(rs.getInt("qtdPessoasEsperadas"));
                e.setIngressosVendidos(rs.getInt("ingressosVendidos"));
                lista.add(e);
            }
            
            rs.close();
            stmt.close();
            Banco.desconectar();
 
         } catch( SQLException ex) {
             ex.printStackTrace();
         }
        
        return lista;
    }
    
    @Override
    public boolean inserir(Evento model) throws SQLException {
        String sql = "insert into Eventos (data, atracao, qtdPessoasEsperadas, valorEntrada, hora, tempoShow)" + "values (?, ?, ?, ?, ?, ?);";
        
        Banco.conectar();
        
        pst = Banco.obterConexao().prepareStatement(sql);
        
        pst.setDate(1, java.sql.Date.valueOf(model.getData()));
        pst.setString(2, model.getAtracao());
        pst.setInt(3, model.getQtdPessoasEsperadas());
        pst.setDouble(4, model.getValorEntrada());
        pst.setTime(5, java.sql.Time.valueOf(model.getHora()));
        pst.setTime(6, java.sql.Time.valueOf(model.getTempoShow()));
        
        
        if(pst.executeUpdate() >= 1) { //tudo certo
            Banco.desconectar();
            return true;
        }
        else {
            Banco.desconectar();
            return false;
        }
    }
        
    @Override
    public boolean remover(Evento model) throws SQLException {
        String sql = "delete from Eventos where atracao = ?;";
        
        Banco.conectar();
        pst = Banco.obterConexao().prepareStatement(sql);

        pst.setInt(1, model.getIdEvento());
        
        //executa o comando
        if(pst.executeUpdate() >= 1) { //tudo certo
            Banco.desconectar();
            return true;
        }
        else {
            Banco.desconectar();
            return false;
        }
    }

    @Override
    public boolean alterar(Evento model) throws SQLException {
        String sql = "update Eventos" +
                    "set atracao = ?, data = ?, hora = ?, tempoShow = ?, qtdPessoasEsperadas = ?, valorEntrada = ?" +
                    "where idEvento = ?;";

        Banco.conectar();
        
        pst = Banco.obterConexao().prepareStatement(sql);
        
        pst.setString(1, model.getAtracao());
        pst.setDate(2, java.sql.Date.valueOf(model.getData()));
        pst.setTime(3, java.sql.Time.valueOf(model.getHora()));
        pst.setTime(4, java.sql.Time.valueOf(model.getTempoShow()));
        pst.setInt(5, model.getQtdPessoasEsperadas());
        pst.setDouble(6, model.getValorEntrada());
        pst.setInt(7, model.getIdEvento());

        
        //executa o comando
        if(pst.executeUpdate() >= 1) { //tudo certo
            Banco.desconectar();
            return true;
        }
        else {
            Banco.desconectar();
            return false;
        }
    }

    @Override
    public Evento buscarID(Evento model) throws SQLException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Collection<Evento> listar(String criterio) throws SQLException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    
}
