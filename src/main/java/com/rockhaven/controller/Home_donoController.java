/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.rockhaven.controller;

import com.rockhaven.App;
import com.rockhaven.DAO.EventoDAO;
import com.rockhaven.model.Evento;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.ResourceBundle;
import java.util.stream.Collectors;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.ScrollEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author souza
 */
public class Home_donoController implements Initializable {
    
    @FXML
    private Button btn_editar_funcionarios;
    @FXML
    private Button btn_gerenciar_eventos;
    @FXML
    private Button btn_relat_finan;
    @FXML
    private Button btn_gen_cli;
    @FXML
    private GridPane container_card;
    @FXML
    private ScrollPane pane_eventos;
    @FXML
    private ImageView img_sair;
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        carregarEventosDoDia();
        
        // Deixar o Scroll mais rápido
        pane_eventos.addEventFilter(ScrollEvent.SCROLL, event -> {
            double deltaY = event.getDeltaY();
            pane_eventos.setVvalue(pane_eventos.getVvalue() - deltaY * 0.010);
        });
    }  
    
    private int cardCount = 0; //Qtd de Cards que já foram adicionados
    private final int colunas = 3; // Qtd de colunas fixa
    
    public void addEvento(String nome, String data) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/rockhaven/view/Card.fxml"));
            AnchorPane card = loader.load();

            CardController controller = loader.getController();
            controller.setEventData(nome, data); // Adiciona os valores na Label do Card
            
            int c = cardCount % colunas;
            int l = cardCount / colunas;

            container_card.add(card, c, l);
            cardCount++;
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    private void carregarEventosDoDia() {
        EventoDAO eventoDAO = new EventoDAO();
        List<Evento> eventosHoje = eventoDAO.listarTodos().stream()
            .filter(e -> e.getData().isEqual(LocalDate.now()))
            .collect(Collectors.toList());

        if (eventosHoje.isEmpty()) {
            System.out.println("Nenhum evento para hoje.");
            return;
        }

        for (Evento e : eventosHoje) {
            addEvento(e.getAtracao(), e.getData().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        }
    }
    
    @FXML
    private void sair(){
        Stage stage = (Stage) img_sair.getScene().getWindow();
        stage.close();
    }
    
    @FXML
    private void editar_func(){
        
    }
    
    @FXML
    private void gerenc_eventos(){
        
    }
    
    @FXML
    private void relatorios_financ(){
        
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
