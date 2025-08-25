/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.rockhaven.controller;

import com.rockhaven.model.Cliente;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;

/**
 * FXML Controller class
 *
 * @author souza
 */
public class CardClienteController implements Initializable {

    @FXML
    private Label lbl_nome;
    @FXML
    private Label lbl_cpf;
    
    private Cliente cliente;
    
    public void setCliente(Cliente c){
        
        this.cliente = c;
        
        lbl_nome.setText(obterNome(c.getNome()));
        lbl_cpf.setText("CPF: " + c.getCpf());    
        
    }
    
    public Cliente getCliente() {
        return cliente;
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
        // TODO
    }    
    
}
