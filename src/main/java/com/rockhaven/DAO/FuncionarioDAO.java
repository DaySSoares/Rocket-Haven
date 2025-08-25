/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.rockhaven.DAO;

import com.rockhaven.model.Evento;
import com.rockhaven.model.Funcionario;
import com.rockhaven.model.Funcionario;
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
public class FuncionarioDAO implements DAO <Funcionario>{
    private Funcionario funcionario;
    
    //para conter os comandos DML
    private PreparedStatement pst; //pacote java.sql
    //para conter os dados vindos do BD
    private ResultSet rs; //pacote java.sql
    
    public static List<Funcionario> listarTodos(){
        List<Funcionario> lista = new ArrayList<>();
        
        String sql = "select idFunc, nome, cpf, cargo, status, dataNascimento, email, telefone from Funcionarios";
         
        try {
            Banco.conectar();
            Connection conn = Banco.obterConexao();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
             
            while(rs.next()){
                Funcionario f = new Funcionario();
                f.setIdFunc(rs.getInt("idFunc"));
                f.setNome(rs.getString("nome"));
                f.setCpf(rs.getString("cpf"));
                f.setCargo(rs.getString("cargo"));
                f.setStatus(rs.getString("status"));
                f.setNascimento(rs.getDate("dataNascimento"));
                f.setEmail(rs.getString("email"));
                f.setTel(rs.getString("telefone"));
                lista.add(f);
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
    public boolean inserir(Funcionario model) throws SQLException{
        String sql = "insert into Funcionarios (nome, cpf, dataNascimento, email, telefone, cargo, status)" + "values (?, ?, ?, ?, ?, ?, ?);";
        
        //Abre a conexao
        Banco.conectar();
        
        //cria o comando preparado
        pst = Banco.obterConexao().prepareStatement(sql);
        
        //coloca os valores dentro do comando
        //substitui as '?' por dados
        pst.setString(1, model.getNome());
        pst.setString(2, model.getCpf());
        java.util.Date utilDate = model.getNascimento();
        pst.setDate(3, new java.sql.Date(utilDate.getTime()));
        pst.setString(4, model.getEmail());
        pst.setString(5, model.getTel());
        pst.setString(6, model.getCargo());
        pst.setString(7, model.getStatus());
        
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
    public boolean remover(Funcionario model) throws SQLException {
        String sql = "delete from Funcionarios where idFunc = ?;";
        
        Banco.conectar();
        pst = Banco.obterConexao().prepareStatement(sql);

        pst.setInt(1, model.getIdFunc());
        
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
    public boolean alterar(Funcionario model) throws SQLException {
        String sql = "update Funcionarios" +
                    "set nome = ?, cpf = ?, dataNascimento = ?, email = ?, telefone = ?, " + 
                    "cargo = ?, status = ?" +
                    "where idFunc = ?;";

        Banco.conectar();
        
        pst = Banco.obterConexao().prepareStatement(sql);
        
        pst.setString(1, model.getNome());
        pst.setString(2, model.getCpf());
        java.util.Date utilDate = model.getNascimento();
        pst.setDate(3, new java.sql.Date(utilDate.getTime()));
        pst.setString(4, model.getEmail());
        pst.setString(5, model.getTel());
        pst.setString(6, model.getCargo());
        pst.setString(7, model.getStatus());
        pst.setInt(8, model.getIdFunc());
        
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
    public Funcionario buscarID(Funcionario model) throws SQLException {
        
        funcionario = null;

        String sql = "select * from Funcionarios where idFunc = ?;";
        
        Banco.conectar();
        
        //cria o comando preparado
        pst = Banco.obterConexao().prepareStatement(sql);
        
        pst.setInt(1, model.getIdFunc());
        
        //Executa o comando SELECT
        rs = pst.executeQuery();
        
        //le o próximo regitro
        if(rs.next()) { //achou 1 registro
            //cria o objeto cliente
            funcionario = new Funcionario();
            //move os dados do resultSet para o objeto cliente
            funcionario.setIdFunc(rs.getInt("idFunc"));
            funcionario.setCpf(rs.getString("nome"));
            funcionario.setNome(rs.getString("cpf"));
            funcionario.setEmail(rs.getString("email"));
            funcionario.setTel(rs.getString("telefone"));
            java.sql.Date sqlDate = rs.getDate("dataNascimento");
            if (sqlDate != null) {
                funcionario.setNascimento(new java.util.Date(sqlDate.getTime()));
            } 
        }
        
        Banco.desconectar();
        //fechar o resultSet
        rs.close();
        
        return funcionario;   
    }

    @Override
    public Collection<Funcionario> listar(String criterio) throws SQLException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
