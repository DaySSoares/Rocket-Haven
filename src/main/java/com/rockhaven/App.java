package com.rockhaven;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.IOException;

public class App extends Application {

    private static Scene scene;
    private static double x = 0;
    private static double y = 0;

    @Override
    public void start(Stage stage) throws IOException {
        //Parent root = loadFXML("/com/rockhaven/view/Home_dono.fxml");
        Parent root = loadFXML("/com/rockhaven/view/Login.fxml");

        scene = new Scene(root);
        stage.initStyle(StageStyle.TRANSPARENT);
        scene.setFill(javafx.scene.paint.Color.TRANSPARENT);

        configurarArrasteJanela(stage, root);

        stage.setScene(scene);
        stage.show();
    }

    // Método reutilizável para trocar de tela com estilo e arraste
    public static void trocarTela(String caminhoFXML, Stage stage) {
        try {
            Parent root = FXMLLoader.load(App.class.getResource(caminhoFXML));
            Scene novaCena = new Scene(root);
            novaCena.setFill(javafx.scene.paint.Color.TRANSPARENT);

            configurarArrasteJanela(stage, root);

            stage.setScene(novaCena);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Aplica lógica de arraste à janela
    private static void configurarArrasteJanela(Stage stage, Parent root) {
        root.setOnMousePressed(event -> {
            x = event.getSceneX();
            y = event.getSceneY();
        });

        root.setOnMouseDragged(event -> {
            stage.setX(event.getScreenX() - x);
            stage.setY(event.getScreenY() - y);
        });
    }

    // Método auxiliar se quiser usar `setRoot` sem trocar a Scene
    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml + ".fxml"));
    }

    // Carrega FXML via caminho completo
    private static Parent loadFXML(String caminhoCompletoFXML) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(caminhoCompletoFXML));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }
}