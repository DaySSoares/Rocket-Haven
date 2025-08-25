/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.rockhaven.controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;

/**
 * FXML Controller class
 *
 * @author souza
 */
public class CardController implements Initializable {

    /**
     * Initializes the controller class.
     */
    
    @FXML private Label lbl_evento;
    @FXML private Label lbl_data;

    @FXML
    private AnchorPane cardContainer; // precisa estar mapeado no FXML do card

    /*
    @FXML
    private void onCardClicked(MouseEvent event) {
        if (listener != null && evento != null) {
            listener.onEventoClick(evento);
        }
    }
    */
    
    @FXML
    private void onCardClicked(){
        
    }
    
    public void setEventData(String name, String date) {
        lbl_evento.setText(name);
        lbl_data.setText(date);
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
        // cardContainer.setOnMouseClicked(this::onCardClicked);
    }    
    
}
