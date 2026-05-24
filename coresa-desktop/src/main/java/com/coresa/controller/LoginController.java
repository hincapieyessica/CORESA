package com.coresa.controller;

import com.coresa.config.ViewManager;
import com.coresa.model.Usuario;
import com.coresa.service.AuthService;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Controlador de la vista login.fxml.
 *
 * Esta clase recibe los eventos de la interfaz JavaFX y se comunica con la capa
 * de servicios para validar el acceso al sistema.
 */
@Component
public class LoginController {

    private final AuthService authService;
    private final ViewManager viewManager;

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label messageLabel;

    public LoginController(AuthService authService, ViewManager viewManager) {
        this.authService = authService;
        this.viewManager = viewManager;
    }

    /**
     * Método ejecutado cuando el usuario presiona el botón Ingresar.
     */
    @FXML
    private void handleLogin() {
        String username = usernameField.getText();
        String password = passwordField.getText();

        Optional<Usuario> usuarioAutenticado = authService.login(username, password);

        if (usuarioAutenticado.isPresent()) {
            messageLabel.setText("");
            viewManager.showMenuView();
        } else {
            messageLabel.setText("Usuario o contraseña incorrectos.");
            passwordField.clear();
        }
    }

    /**
     * Limpia los campos del formulario.
     */
    @FXML
    private void handleClear() {
        usernameField.clear();
        passwordField.clear();
        messageLabel.setText("");
        usernameField.requestFocus();
    }
}
