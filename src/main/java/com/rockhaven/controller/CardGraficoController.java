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
import javafx.scene.layout.AnchorPane;

/**
 * FXML Controller class
 *
 * @author souza
 */
public class CardGraficoController implements Initializable {

    @FXML
    private Label lbl_atracao;
    @FXML
    private Label lbl_data;
    @FXML
    private Label lbl_ingressosVendidos;
    @FXML
    private Label lbl_pessoasEsperadas;
    @FXML
    private AnchorPane cardContainer;
    
    public void setCardData(String atracao, String data, int ingressosVendidos, int qtdPessoasEsperadas) {
        lbl_atracao.setText(atracao);
        lbl_data.setText(data);
        lbl_ingressosVendidos.setText("Ingressos Vendidos: " + ingressosVendidos);
        lbl_pessoasEsperadas.setText("Pessoas Esperadas: " + qtdPessoasEsperadas);
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
}
