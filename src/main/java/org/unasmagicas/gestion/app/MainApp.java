package org.unasmagicas.gestion.app;

import javafx.application.Application;
import javafx.stage.Stage;

public class MainApp extends Application {
    @Override
    public void init() {
        System.out.println("init(): Inicio de aplicación Uñas Mágicas");
    }

    @Override
    public void start(Stage primaryStage) {
        AppNavigator.setStage(primaryStage);
        AppNavigator.showView("lista-view.fxml", "Gestión de Pedidos - Uñas Mágicas");
    }

    @Override
    public void stop() {
        System.out.println("stop(): Cerrando aplicación Uñas Mágicas");
    }

    public static void main(String[] args) {
        launch(args);
    }
}