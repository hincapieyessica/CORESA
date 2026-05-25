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
 * de servicios para validar el acceso al sistema mediante base de datos.
 */
@Component
public class LoginController {

    private final AuthService authService;
    private final ViewManager viewManager;

    /**
     * Campo de texto para el nombre de usuario.
     */
    @FXML
    private TextField usernameField;

    /**
     * Campo de texto oculto para la contraseña.
     */
    @FXML
    private PasswordField passwordField;

    /**
     * Etiqueta para mostrar mensajes de error al usuario.
     */
    @FXML
    private Label messageLabel;

    /**
     * Inyección de dependencias para el controlador.
     * @param authService Servicio de autenticación.
     * @param viewManager Administrador de vistas para navegación.
     */
    public LoginController(AuthService authService, ViewManager viewManager) {
        this.authService = authService;
        this.viewManager = viewManager;
    }

    /**
     * Método ejecutado cuando el usuario presiona el botón Ingresar.
     * Recupera las credenciales, valida usando el servicio y redirige
     * si son correctas, o muestra un error en caso contrario.
     */
    @FXML
    private void handleLogin() {
        String username = usernameField.getText();
        String password = passwordField.getText();

        Optional<Usuario> usuarioAutenticado = authService.login(username, password);

        if (usuarioAutenticado.isPresent()) {
            messageLabel.setText("");
            // Podríamos guardar el usuario en sesión aquí si fuera necesario
            // System.out.println("Logueado como rol: " + usuarioAutenticado.get().getRol().getNombreRol());
            viewManager.showMenuView();
        } else {
            messageLabel.setText("Usuario o contraseña incorrectos.");
            passwordField.clear();
        }
    }

    /**
     * Método ejecutado al presionar el botón de cerrar (X).
     */
    @FXML
    private void handleClose() {
        javafx.application.Platform.exit();
        System.exit(0);
    }
}
