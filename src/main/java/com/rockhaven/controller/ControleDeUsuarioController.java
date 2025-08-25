/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.rockhaven.controller;

import com.rockhaven.DAO.FuncionarioDAO;
import com.rockhaven.model.Funcionario;
import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class ControleDeUsuarioController extends BaseController implements Initializable {

    @FXML private Button btn_remove_user;
    @FXML private Button btn_save_user;
    @FXML private ImageView img_sair;
    @FXML private ImageView img_voltar;
    @FXML private TextField txt_cod;
    @FXML private TextField txt_cpf;
    @FXML private TextField txt_nome;
    @FXML private TextField txt_email;
    @FXML private TextField txt_tel;
    @FXML private TextField txt_search_cod; 
    @FXML private ComboBox<String> cmb_cargo;
    @FXML private ComboBox<String> cmb_status;
    @FXML private VBox container_funcionarios;
    @FXML private Label lbl_nome;
    @FXML private Label lbl_cod;
    @FXML private ScrollPane pane_funcionarios;

    private ObservableList<String> cargo = FXCollections.observableArrayList();
    private ObservableList<String> status = FXCollections.observableArrayList();
    private Funcionario funcionarioSelecionado;
    private FuncionarioDAO funcionarioDAO;
    private Funcionario funcionario;
    private boolean incluindo = true;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        preencherCargos();
        preencherStatus();
        aplicarScrollRapido(pane_funcionarios);
        funcionarioDAO = new FuncionarioDAO();
        carregarFuncionarioSelecionado();
        carregarFuncionariosCard();
        aplicarMascaras();
    }

    private void preencherCargos() {
        cargo.addAll("Administrador", "Gerente", "Marketing", "Caixa", "Segurança");
        cmb_cargo.setItems(cargo);
    }

    private void preencherStatus() {
        status.addAll("Ativo", "Desativado");
        cmb_status.setItems(status);
    }

    @FXML
    private void sair() {
        Stage stage = (Stage) img_sair.getScene().getWindow();
        stage.close();
    }

    @FXML
    public void voltar_home(MouseEvent event) {
        super.voltar_home(event);
    }

    private void preencherCampos(Funcionario f) {
        funcionarioSelecionado = f;

        txt_cod.setText(String.valueOf(f.getIdFunc()));
        txt_nome.setText(f.getNome());
        txt_cpf.setText(f.getCpf());
        txt_email.setText(f.getEmail());
        txt_tel.setText(f.getTel());
        cmb_cargo.setValue(f.getCargo());
        cmb_status.setValue(f.getStatus());

        carregarFuncionarioSelecionado();
    }

    private void carregarFuncionarioSelecionado() {
        if (funcionarioSelecionado != null) {
            lbl_nome.setText("Nome: " + funcionarioSelecionado.getNome());
            lbl_cod.setText("ID: " + funcionarioSelecionado.getIdFunc());
        }
    }

    private void carregarFuncionariosCard() {
        List<Funcionario> funcionarios = funcionarioDAO.listarTodos();

        container_funcionarios.getChildren().clear();

        for (Funcionario f : funcionarios) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/rockhaven/view/CardFuncionario.fxml"));
                AnchorPane card = loader.load();

                CardFuncionarioController controller = loader.getController();
                controller.setFuncionario(f);

                card.setOnMouseClicked(event -> preencherCampos(f));
                card.getStyleClass().add("card-gerenciar");

                container_funcionarios.getChildren().add(card);
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }

    @FXML
    private void removerUser() {
        if (funcionarioSelecionado != null) {
            
            try {
                funcionarioDAO.remover(funcionarioSelecionado);
                carregarFuncionariosCard();
                limparCampos();
                
            } catch(Exception e) {
                e.printStackTrace();
            }
        }
    }
    

    private boolean validarDados() {
        if(txt_nome.getText().isEmpty() ||
                txt_cpf.getText().isEmpty() ||
                txt_tel.getText().isEmpty() || 
                txt_email.getText().isEmpty()) {
            msg("Por favor, preencher todos os dados");
            return false;
        }
        else {
            return true;
        }
    }
    
    private Funcionario carregar_Model() {
        String nome = txt_nome.getText();
        String cpf = txt_cpf.getText();
        String email = txt_email.getText();
        String tel = txt_tel.getText();
        
        if (funcionario == null) {
            funcionario = new Funcionario();
        }
        funcionario.setNome(nome);
        funcionario.setCpf(cpf);
        funcionario.setEmail(email);
        funcionario.setTel(tel);
        funcionario.setCargo(cmb_cargo.getValue());
        funcionario.setStatus(cmb_status.getValue());
        
        return funcionario;        
    }
    
    @FXML
    private void salvarUser() {
        if(!validarDados()) {
            return;
        }

        funcionario = carregar_Model();
        if (funcionario == null) return;
        
        try {
            if(incluindo) {
                if(funcionarioDAO.inserir(funcionario)) {
                    msg("funcionario incluído com sucesso!!!");
                    limparCampos();
                    carregarFuncionariosCard();
                    incluindo = true;
                    funcionario = null;
                }
                else {
                    msg("Erro na Inclusão");
                }
            }
            else {
                if(funcionarioDAO.inserir(funcionario)) {
                    msg("funcionario alterado com sucesso!!!");
                    limparCampos();
                    carregarFuncionariosCard();
                    incluindo = true;
                    funcionario = null;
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

    private void limparCampos() {
        txt_cod.clear();
        txt_nome.clear();
        txt_cpf.clear();
        txt_email.clear();
        txt_tel.clear();
        cmb_cargo.setValue(null);
        cmb_status.setValue(null);
        lbl_nome.setText("Nome:");
        lbl_cod.setText("ID:");
    }
    
    private void aplicarMascaras() {
        mascaraCPF(txt_cpf);
        mascaraTelefone(txt_tel);
    }
    
    @FXML
    private void addUser() {
        limparCampos();
        /*
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/CadastrarUser.fxml"));
            Parent root = loader.load();

            // Pega o controller da tela de cadastro
            NewUserController controller = loader.getController();

            // Cria e configura o Stage
            Stage stage = new Stage();
            stage.setTitle("Cadastrar Novo Usuário");
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL); // Trava a janela do fundo
            stage.setResizable(false);

            // Quando o usuário for salvo, exibir mensagem e fechar
            controller.setOnUserSaved(() -> {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Sucesso");
                alert.setHeaderText(null);
                alert.setContentText("Usuário salvo com sucesso!");
                alert.showAndWait();
                stage.close(); // Fecha a tela de cadastro
            });
            
            stage.show();
       
        } catch (IOException e) {
            e.printStackTrace();
        }
        */
    }

}