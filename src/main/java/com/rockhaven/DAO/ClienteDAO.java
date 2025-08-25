/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.rockhaven.DAO;

import com.rockhaven.model.Cliente;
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
public class ClienteDAO implements DAO <Cliente> {
    
    private Cliente cliente;
    
    //para conter os comandos DML
    private PreparedStatement pst; //pacote java.sql
    //para conter os dados vindos do BD
    private ResultSet rs; //pacote java.sql
    
    public static List<Cliente> listarTodos(){
        List<Cliente> lista = new ArrayList<>();
        
        String sql = "select codCli, nome, cpf, dataNascimento, email, telefone from Clientes";
         
        try {
            Banco.conectar();
            Connection conn = Banco.obterConexao();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
             
            while(rs.next()){
                Cliente c = new Cliente();
                c.setCodCli(rs.getInt("codCli"));
                c.setNome(rs.getString("nome"));
                c.setCpf(rs.getString("cpf"));
                c.setNascimento(rs.getDate("dataNascimento"));
                c.setEmail(rs.getString("email"));
                c.setTel(rs.getString("telefone"));

                lista.add(c);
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
    public boolean inserir(Cliente model) throws SQLException{
        String sql = "insert into Clientes (nome, cpf, dataNascimento, email, telefone)" + "values (?, ?, ?, ?, ?);";
        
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
    public boolean remover(Cliente model) throws SQLException {
        
        String sql = "delete from Clientes where codCli = ?;";
        
        Banco.conectar();
        pst = Banco.obterConexao().prepareStatement(sql);

        pst.setInt(1, model.getCodCli());
        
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
    public boolean alterar(Cliente model) throws SQLException {
        
        String sql = "update Clientes" +
                    "set nome = ?, cpf = ?, dataNascimento = ?, email = ?, telefone = ?" +
                    "where codCli = ?;";

        Banco.conectar();
        
        pst = Banco.obterConexao().prepareStatement(sql);
        
        pst.setString(1, model.getNome());
        pst.setString(2, model.getCpf());
        java.util.Date utilDate = model.getNascimento();
        pst.setDate(3, new java.sql.Date(utilDate.getTime()));
        pst.setString(4, model.getEmail());
        pst.setString(5, model.getTel());
        pst.setInt(6, model.getCodCli());
        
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
    public Cliente buscarID(Cliente model) throws SQLException {
        
        cliente = null;

        String sql = "select * from Clientes where codCli = ?;";
        
        Banco.conectar();
        
        //cria o comando preparado
        pst = Banco.obterConexao().prepareStatement(sql);
        
        pst.setInt(1, model.getCodCli());
        
        //Executa o comando SELECT
        rs = pst.executeQuery();
        
        //le o próximo regitro
        if(rs.next()) { //achou 1 registro
            //cria o objeto cliente
            cliente = new Cliente();
            //move os dados do resultSet para o objeto cliente
            cliente.setCodCli(rs.getInt("codCli"));
            cliente.setCpf(rs.getString("nome"));
            cliente.setNome(rs.getString("cpf"));
            cliente.setEmail(rs.getString("email"));
            cliente.setTel(rs.getString("telefone"));
            java.sql.Date sqlDate = rs.getDate("dataNascimento");
            if (sqlDate != null) {
                cliente.setNascimento(new java.util.Date(sqlDate.getTime()));
            } 
        }
        
        Banco.desconectar();
        //fechar o resultSet
        rs.close();
        
        return cliente;        
    }

    @Override
    public Collection<Cliente> listar(String criterio) throws SQLException {
        
        //criar uma coleção
        Collection<Cliente> listagem = new ArrayList<>();
        
        cliente = null;

        String sql = "select * from Clientes ";
        //colocar filtro ou nao
        if(criterio.length() != 0) {
            sql += "where " + criterio;
        }
        
        //conecta ao banco
        Banco.conectar();
        
        pst = Banco.obterConexao().prepareStatement(sql);
        
        //Executa o comando SELECT
        rs = pst.executeQuery();
        
        //le o próximo regitro
        while(rs.next()) {
            listagem.add(cliente);
        }
        
        Banco.desconectar();
        rs.close();
        
        
        return listagem;
    }
    
}
