package org.unasmagicas.gestion.app;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.unasmagicas.gestion.controller.FormController;
import org.unasmagicas.gestion.model.PedidoUnas;

public class AppNavigator {
    private static Stage mainStage;
    public static void setStage(Stage stage) { mainStage = stage; }
    public static void showView(String fxml, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(AppNavigator.class.getResource("/view/" + fxml));
            Parent root = loader.load();
            mainStage.setTitle(title);
            mainStage.setScene(new Scene(root, 960, 560));
            mainStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void showViewWithData(String fxml, String title, PedidoUnas pedido) {
        try {
            FXMLLoader loader = new FXMLLoader(AppNavigator.class.getResource("/view/" + fxml));
            Parent root = loader.load();
            //
            FormController controller = loader.getController();
            controller.initData(pedido);
            //
            mainStage.setTitle(title);
            mainStage.setScene(new Scene(root, 960, 560));
            mainStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}