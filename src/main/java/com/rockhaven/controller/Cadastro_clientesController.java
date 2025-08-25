/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.rockhaven.controller;

import com.rockhaven.DAO.ClienteDAO;
import com.rockhaven.model.Cliente;
import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author souza
 */

public class Cadastro_clientesController extends BaseController implements Initializable {

    @FXML
    private Button btn_save_cli;
    @FXML
    private Button btn_remove_cli;
    @FXML
    private TextField txt_nome;
    @FXML
    private TextField txt_email;
    @FXML
    private TextField txt_cpf;
    @FXML
    private TextField txt_tel;
    @FXML
    private TextField txt_data_nasc;
    @FXML 
    private VBox container_clientes;
    @FXML
    private ImageView img_sair;
    @FXML
    private ImageView img_voltar;
    @FXML 
    private Label lbl_nome;
    @FXML 
    private Label lbl_cpf;
    
    private Cliente cliente;
    private ClienteDAO clienteDAO;
    private Cliente cliSelecionado;
    private boolean incluindo = true;
    

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        clienteDAO = new ClienteDAO();
        carregarClientesCard();
        aplicarMascaras();
    }    
    
    @FXML
    private void sair(){
        Stage stage = (Stage) img_sair.getScene().getWindow();
        stage.close();
    }
    
    @FXML
    public void voltar_home(MouseEvent event) {
        super.voltar_home(event);
    }

    /**
     * Testa se todos os campos estão preenchidos
     * @return 
     */
    private boolean validarDados() {
        if(txt_nome.getText().isEmpty() ||
                txt_cpf.getText().isEmpty() ||
                txt_data_nasc.getText().isEmpty() || 
                txt_tel.getText().isEmpty() || 
                txt_email.getText().isEmpty()) {
            msg("Por favor, preencher todos os dados");
            return false;
        }
        else {
            return true;
        }
    }
    
    private Cliente carregar_Model() {
        String nome = txt_nome.getText();
        String cpf = txt_cpf.getText();
        String email = txt_email.getText();
        String tel = txt_tel.getText();
        Date dataNascimento = null;
        try {
            dataNascimento = new SimpleDateFormat("dd/MM/yyyy").parse(txt_data_nasc.getText());
        } catch (ParseException e) {
            msg("Formato de data inválido. Use dd/MM/yyyy.");
            return null;
        }
        
        if (cliente == null) {
            cliente = new Cliente();
        }
        cliente.setNome(nome);
        cliente.setCpf(cpf);
        cliente.setNascimento(dataNascimento);
        cliente.setEmail(email);
        cliente.setTel(tel);
        
        return cliente;        
    }
    
    private void limparDados() {
        txt_nome.clear();
        txt_cpf.clear();
        txt_data_nasc.clear();
        txt_email.clear();
        txt_tel.clear();
        cliente = null;
        incluindo = true;
    }
    
    @FXML
    private void salvarCli(){
        if(!validarDados()) {
            return;
        }

        cliente = carregar_Model();
        if (cliente == null) return;
        
        try {
            if(incluindo) {
                if(clienteDAO.inserir(cliente)) {
                    msg("Cliente incluído com sucesso!!!");
                    limparDados();
                }
                else {
                    msg("Erro na Inclusão");
                }
            }
            else {
                if(clienteDAO.alterar(cliente)) {
                    msg("Cliente alterado com sucesso!!!");
                    limparDados();
                }
                else {
                    msg("Erro na Alteração");
                }
            }
        }
        catch (SQLException ex) {
            msg("Erro na Gravação\n" + ex.getMessage());
        }
    }
    
    
    
    @FXML
    private void removerCli(){
        if (cliente == null || cliente.getCodCli() == 0) {
            msg("Selecione um cliente para remover.");
            return;
        }
        try {
            if (clienteDAO.remover(cliente)) {
                msg("Cliente removido com sucesso!!!");
                limparDados();
            } else {
                msg("Erro ao remover cliente.");
            }
        } catch (SQLException ex) {
            msg("Erro na remoção\n" + ex.getMessage());
        }
    }
    
    public void carregarCliEdit(Cliente cliente) {
        this.cliente = cliente;
        this.incluindo = false;
        txt_nome.setText(cliente.getNome());
        txt_cpf.setText(cliente.getCpf());
        txt_email.setText(cliente.getEmail());
        txt_tel.setText(cliente.getTel());
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        txt_data_nasc.setText(sdf.format(cliente.getNascimento()));
    }
    
    private void carregarClienteSelecionado() {
        if (cliSelecionado != null) {
            lbl_nome.setText("Nome: " + cliSelecionado.getNome());
            lbl_cpf.setText("CPF: " + cliSelecionado.getCpf());
        }
    }
    
    private void carregarClientesCard() {
        List<Cliente> clientes = ClienteDAO.listarTodos();

        container_clientes.getChildren().clear();

        for (Cliente c : clientes) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/rockhaven/view/CardCliente.fxml"));
                AnchorPane card = loader.load();

                CardClienteController controller = loader.getController();
                controller.setCliente(c);

                card.setOnMouseClicked(event -> carregarCliEdit(c));
                card.getStyleClass().add("card-gerenciar");

                container_clientes.getChildren().add(card);
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }  
    
    private void aplicarMascaras() {
        mascaraCPF(txt_cpf);
        mascaraTelefone(txt_tel);
        mascaraData(txt_data_nasc);
    }
    
}
