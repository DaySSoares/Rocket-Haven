/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.rockhaven.controller;

import com.rockhaven.App;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.ScrollEvent;
import javafx.stage.Stage;
/**
 *
 * @author souza
 */
public class BaseController {
    public void voltar_home(MouseEvent event) {
        Node node = (Node) event.getSource();
        Stage stage = (Stage) node.getScene().getWindow();
        App.trocarTela("/com/rockhaven/view/Home_dono.fxml", stage);
    }
    
    protected void aplicarScrollRapido(ScrollPane scrollPane){
        scrollPane.addEventFilter(ScrollEvent.SCROLL, event -> {
            double deltaY = event.getDeltaY();
            scrollPane.setVvalue(scrollPane.getVvalue() - deltaY * 0.010); // fator ajustável
        });
    }
    
    public void msg(String msg) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Mensagem");
        alerta.setHeaderText(msg);
        alerta.setContentText("");

        alerta.showAndWait(); 
    }
    
    protected static void mascaraData(TextField textField) {
        textField.textProperty().addListener((obs, oldText, newText) -> {
            String value = newText.replaceAll("[^\\d]", "");
            if (value.length() > 8) value = value.substring(0, 8);
            StringBuilder result = new StringBuilder();

            int i = 0;
            if (value.length() > 2) result.append(value, i, i += 2).append("/");
            if (value.length() > 4) result.append(value, i, i += 2).append("/");
            if (i < value.length()) result.append(value.substring(i));

            textField.setText(result.toString());
            textField.positionCaret(result.length());
        });
    }
    
    protected static void mascaraHora(TextField textField) {
        textField.textProperty().addListener((obs, oldText, newText) -> {
            String value = newText.replaceAll("[^\\d]", "");
            if (value.length() > 4) value = value.substring(0, 4);
            StringBuilder result = new StringBuilder();

            int i = 0;
            if (value.length() > 2) result.append(value, i, i += 2).append(":");
            if (i < value.length()) result.append(value.substring(i));

            textField.setText(result.toString());
            textField.positionCaret(result.length());
        });
    }
    
    protected static void mascaraCPF(TextField textField) {
        textField.textProperty().addListener((obs, oldText, newText) -> {
            String value = newText.replaceAll("[^\\d]", "");
            if (value.length() > 11) value = value.substring(0, 11);
            StringBuilder result = new StringBuilder();

            int i = 0;
            if (value.length() > 3) result.append(value, i, i += 3).append(".");
            if (value.length() > 6) result.append(value, i, i += 3).append(".");
            if (value.length() > 9) result.append(value, i, i += 3).append("-");
            if (i < value.length()) result.append(value.substring(i));

            textField.setText(result.toString());
            textField.positionCaret(result.length());
        });
    }
    
    protected static void mascaraTelefone(TextField textField) {
        textField.textProperty().addListener((obs, oldText, newText) -> {
            String value = newText.replaceAll("[^\\d]", "");
            if (value.length() > 11) value = value.substring(0, 11);
            StringBuilder result = new StringBuilder();

            int i = 0;
            if (value.length() >= 1) result.append("(");
            if (value.length() >= 2) result.append(value, i, i += 2).append(") ");
            if (value.length() > 6) result.append(value, i, i += 5).append("-");
            else if (value.length() > 2) result.append(value.substring(i));
            if (i < value.length()) result.append(value.substring(i));

            textField.setText(result.toString());
            textField.positionCaret(result.length());
        });
    }
    
    protected static void mascaraMonetaria(TextField campo) {
        campo.textProperty().addListener((obs, old, novo) -> {
            String limpo = novo.replaceAll("[^\\d]", "");
            if (limpo.isEmpty()) limpo = "0";

            double valor = Double.parseDouble(limpo) / 100.0;
            String formatado = String.format("R$ %,.2f", valor).replace(".", "#").replace(",", ",").replace("#", ".");

            campo.setText(formatado);
            campo.positionCaret(campo.getText().length());
        });
    }
    
    public static double desformatarValor(String texto) {
        texto = texto.replace("R$", "").replace(".", "").replace(",", ".").trim();
        return Double.parseDouble(texto);
    }
            
}


