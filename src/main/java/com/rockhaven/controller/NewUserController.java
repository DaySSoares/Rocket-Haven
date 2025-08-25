/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.rockhaven.controller;

import com.rockhaven.DAO.UserDAO;
import com.rockhaven.model.User;
import java.net.URL;
import java.sql.Connection;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

/**
 * FXML Controller class
 *
 * @author souza
 */
public class NewUserController implements Initializable {

    @FXML
    private TextField txtCpf;

    @FXML
    private PasswordField txtSenha;

    private Connection conn;
    private UserDAO userDAO;

    private Runnable onUserSaved;

    public void setOnUserSaved(Runnable onUserSaved) {
        this.onUserSaved = onUserSaved;
    }
    
    public void setConnection(Connection conn) {
        this.conn = conn;
        this.userDAO = new UserDAO(conn);
    }

    @FXML
    private void cadastrarUsuario() {
        String cpf = txtCpf.getText();
        String senha = txtSenha.getText();

        if (cpf.isEmpty() || senha.isEmpty()) {
            mostrarAlerta("Erro", "Todos os campos são obrigatórios.");
            return;
        }

        if (!userDAO.cpfExisteEmFuncionarios(cpf)) {
            mostrarAlerta("Erro", "CPF não está cadastrado como funcionário.");
            return;
        }

        if (userDAO.usuarioExiste(cpf)) {
            mostrarAlerta("Erro", "Já existe um usuário com este CPF.");
            return;
        }

        User novoUser = new User(cpf, senha);
        boolean sucesso = userDAO.cadastrarUsuario(novoUser);

        if (sucesso) {
            if (onUserSaved != null) {
                onUserSaved.run(); // Notifica a tela anterior e fecha a atual
            }
        } else {
            mostrarAlerta("Erro", "Erro ao cadastrar usuário.");
        }

    }

    private void mostrarAlerta(String titulo, String mensagem) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
}
