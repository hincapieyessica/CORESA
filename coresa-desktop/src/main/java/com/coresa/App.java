package com.coresa;

import com.coresa.config.ViewManager;
import javafx.application.Application;
import javafx.stage.Stage;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

/**
 * Punto de entrada de la aplicación de escritorio CORESA.
 *
 * Esta clase inicia JavaFX y, al mismo tiempo, levanta el contexto de Spring Boot
 * para poder usar servicios y repositorios como capa backend interna.
 */
public class App extends Application {

    private ConfigurableApplicationContext springContext;

    @Override
    public void init() {
        springContext = new SpringApplicationBuilder(CoresaApplication.class)
                .headless(false)
                .run();
    }

    @Override
    public void start(Stage primaryStage) {
        ViewManager viewManager = springContext.getBean(ViewManager.class);
        viewManager.setPrimaryStage(primaryStage);
        viewManager.showLoginView();
    }

    @Override
    public void stop() {
        springContext.close();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
