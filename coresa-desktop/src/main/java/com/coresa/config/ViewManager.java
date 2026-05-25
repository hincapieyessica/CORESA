package com.coresa.config;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.net.URL;

/**
 * Clase responsable de controlar la navegación entre pantallas JavaFX.
 *
 * Esta clase permite cargar archivos FXML y conectar sus controladores con
 * Spring Boot usando controllerFactory.
 */
@Component
public class ViewManager {

    private final ApplicationContext applicationContext;
    private Stage primaryStage;

    public ViewManager(ApplicationContext applicationContext) {
        this.applicationContext = applicationContext;
    }

    public void setPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
        this.primaryStage.initStyle(javafx.stage.StageStyle.UNDECORATED);
        this.primaryStage.setTitle("CORESA - Sistema POS");
        this.primaryStage.setResizable(false);
    }

    public void showLoginView() {
        loadView("/com/coresa/view/login.fxml", "CORESA - Inicio de sesión");
    }

    public void showMenuView() {
        loadView("/com/coresa/view/menu.fxml", "CORESA - Menú principal");
    }

    private void loadView(String fxmlPath, String title) {
        try {
            URL resource = getClass().getResource(fxmlPath);
            if (resource == null) {
                throw new IllegalStateException("No se encontró la vista: " + fxmlPath);
            }

            FXMLLoader loader = new FXMLLoader(resource);
            loader.setControllerFactory(applicationContext::getBean);
            Parent root = loader.load();

            Scene scene = new Scene(root);
            URL css = getClass().getResource("/com/coresa/css/styles.css");
            if (css != null) {
                scene.getStylesheets().add(css.toExternalForm());
            }

            primaryStage.setTitle(title);
            primaryStage.setScene(scene);
            primaryStage.centerOnScreen();
            primaryStage.show();
        } catch (IOException exception) {
            throw new RuntimeException("Error al cargar la vista: " + fxmlPath, exception);
        }
    }
}
