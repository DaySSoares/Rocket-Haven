/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.rockhaven.controller;

import com.rockhaven.model.Cliente;
import com.rockhaven.model.Funcionario;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;

/**
 * FXML Controller class
 *
 * @author souza
 */
public class CardFuncionarioController implements Initializable {

    @FXML
    private Label lbl_nome;
    @FXML
    private Label lbl_cod;
    @FXML 
    private ImageView img_perfil;
    
    private Funcionario funcionario;
    
    public void setFuncionario(Funcionario f){
        
        this.funcionario = f;
        
        lbl_nome.setText(obterNome(f.getNome()));
        lbl_cod.setText("ID: " + f.getIdFunc());    
        
    }
    
    public Funcionario getFuncionario() {
        return funcionario;
    }
    
    private String obterNome(String nomeCompleto){
        
        String[] partes = nomeCompleto.trim().split("\\s+");
        
        if (partes.length == 1){
            return partes[0];
        }
        
        return partes[0] + " " + partes[partes.length - 1];
        
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        
    }    

    void setCliente(Cliente c) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
