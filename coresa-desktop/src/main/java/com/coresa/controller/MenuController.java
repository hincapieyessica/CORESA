package com.coresa.controller;

import com.coresa.config.ViewManager;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import org.springframework.stereotype.Component;

/**
 * Controlador de la vista menu.fxml.
 *
 * Por ahora el menú muestra los módulos principales del sistema CORESA.
 * En próximas evidencias se pueden conectar módulos como ventas, inventario,
 * clientes, caja y facturación.
 */
@Component
public class MenuController {

    private final ViewManager viewManager;

    public MenuController(ViewManager viewManager) {
        this.viewManager = viewManager;
    }

    @FXML
    private void handleVentas() {
        showInfo("Módulo de Ventas", "El módulo de Ventas / POS se implementará en la siguiente fase.");
    }

    @FXML
    private void handleInventario() {
        showInfo("Módulo de Inventario", "Funcionalidad pendiente para próximas fases del proyecto.");
    }

    @FXML
    private void handleClientes() {
        showInfo("Módulo de Clientes", "Funcionalidad pendiente para próximas fases del proyecto.");
    }

    @FXML
    private void handleCaja() {
        showInfo("Módulo de Caja", "Funcionalidad pendiente para próximas fases del proyecto.");
    }

    @FXML
    private void handleLogout() {
        viewManager.showLoginView();
    }

    private void showInfo(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
