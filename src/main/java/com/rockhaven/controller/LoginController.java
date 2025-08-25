/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.rockhaven.controller;

import com.rockhaven.App;
import com.rockhaven.DAO.UserDAO;
import com.rockhaven.model.User;
import com.rockhaven.persistencia.Banco;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author souza
 */
public class LoginController extends BaseController implements Initializable {

    @FXML
    private ImageView img_logo;

    @FXML
    private TextField txt_cpf;
    @FXML
    private TextField txt_senha;
    
    @FXML
    private ImageView img_sair;
    
    private User user;
    private UserDAO userDAO;
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
       // txt_user.setStyle("-fx-background-color: yellow;");
       
    }  
    
    @FXML
    private void sair(){
        Stage stage = (Stage) img_sair.getScene().getWindow();
        stage.close();
    }
    
    private User carregar_Model() {
        String cpf = txt_cpf.getText();
        String senha = txt_senha.getText();
        
        if (user == null) {
            user = new User();
        }
        
        user.setCpf(cpf);
        user.setSenha(senha);
        
        return user;        
    }
    
    @FXML
    private void entrar() {
        
        user = carregar_Model();
        if (user == null) return;

        try {
            Banco.conectar(); // garante que a conexão está aberta
            Connection conn = Banco.obterConexao(); // usa a conexão da classe Banco

            UserDAO userDAO = new UserDAO(conn); // passa a conexão para o DAO
            boolean loginValido = userDAO.validarLogin(user.getCpf(), user.getSenha());

            if (loginValido) {
                System.out.println("Login efetuado com sucesso!");
            } else {
                msg("CPF ou senha inválidos!");
            }

            Banco.desconectar(); // fecha a conexão ao final
        } catch (SQLException ex) {
            msg("Erro de Login\n" + ex.getMessage());
        }
        
    }
    
    @FXML
    private void mudar_tela(MouseEvent event) {
        Node node = (Node) event.getSource();
        Object userData = node.getUserData();

        if (userData != null) {
            String destino = userData.toString();
            Stage stage = (Stage) node.getScene().getWindow();
            App.trocarTela("/com/rockhaven/view/" + destino + ".fxml", stage);
        } else {
            System.out.println("userData não definido no componente clicado.");
        }
    }
    
}
