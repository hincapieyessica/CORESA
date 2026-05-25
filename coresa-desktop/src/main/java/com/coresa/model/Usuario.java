package com.coresa.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Modelo que representa un usuario del sistema CORESA.
 *
 * Esta clase mapea a la tabla 'usuario' en la base de datos, manejando
 * las credenciales, información personal y el rol asignado al usuario.
 */
@Entity
@Table(name = "usuario")
public class Usuario {

    /**
     * Identificador único del usuario.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Integer idUsuario;

    /**
     * Nombre del usuario.
     */
    @Column(name = "nombre", nullable = false, length = 60)
    private String nombre;

    /**
     * Apellido del usuario.
     */
    @Column(name = "apellido", nullable = false, length = 60)
    private String apellido;

    /**
     * Documento de identidad del usuario. Debe ser único.
     */
    @Column(name = "documento", nullable = false, unique = true, length = 20)
    private String documento;

    /**
     * Correo electrónico del usuario. Debe ser único.
     */
    @Column(name = "correo", nullable = false, unique = true, length = 100)
    private String correo;

    /**
     * Número de teléfono del usuario.
     */
    @Column(name = "telefono", length = 20)
    private String telefono;

    /**
     * Nombre de usuario usado para iniciar sesión. Debe ser único.
     */
    @Column(name = "username", nullable = false, unique = true, length = 40)
    private String username;

    /**
     * Hash de la contraseña del usuario.
     */
    @Column(name = "password_hash", nullable = false, length = 255)
    private String passwordHash;

    /**
     * Estado de la cuenta del usuario (Activo o Inactivo).
     */
    @Column(name = "estado", nullable = false, columnDefinition = "ENUM('Activo','Inactivo')")
    private String estado = "Activo";

    /**
     * Fecha y hora en la que se creó el usuario.
     */
    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    private LocalDateTime fechaCreacion = LocalDateTime.now();

    /**
     * Rol asignado a este usuario. Representa la llave foránea id_rol.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_rol", nullable = false)
    private Rol rol;

    /**
     * Constructor vacío requerido por JPA.
     */
    public Usuario() {
    }

    // --- Getters y Setters con Javadoc ---

    /**
     * Obtiene el identificador del usuario.
     * @return El ID del usuario.
     */
    public Integer getIdUsuario() {
        return idUsuario;
    }

    /**
     * Establece el identificador del usuario.
     * @param idUsuario El ID a establecer.
     */
    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    /**
     * Obtiene el nombre del usuario.
     * @return El nombre.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre del usuario.
     * @param nombre El nombre a establecer.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene el apellido del usuario.
     * @return El apellido.
     */
    public String getApellido() {
        return apellido;
    }

    /**
     * Establece el apellido del usuario.
     * @param apellido El apellido a establecer.
     */
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    /**
     * Obtiene el documento del usuario.
     * @return El documento.
     */
    public String getDocumento() {
        return documento;
    }

    /**
     * Establece el documento del usuario.
     * @param documento El documento a establecer.
     */
    public void setDocumento(String documento) {
        this.documento = documento;
    }

    /**
     * Obtiene el correo del usuario.
     * @return El correo.
     */
    public String getCorreo() {
        return correo;
    }

    /**
     * Establece el correo del usuario.
     * @param correo El correo a establecer.
     */
    public void setCorreo(String correo) {
        this.correo = correo;
    }

    /**
     * Obtiene el teléfono del usuario.
     * @return El teléfono.
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Establece el teléfono del usuario.
     * @param telefono El teléfono a establecer.
     */
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    /**
     * Obtiene el nombre de usuario (username).
     * @return El username.
     */
    public String getUsername() {
        return username;
    }

    /**
     * Establece el nombre de usuario (username).
     * @param username El username a establecer.
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Obtiene el hash de la contraseña.
     * @return El hash de la contraseña.
     */
    public String getPasswordHash() {
        return passwordHash;
    }

    /**
     * Establece el hash de la contraseña.
     * @param passwordHash El hash de la contraseña.
     */
    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    /**
     * Obtiene el estado de la cuenta.
     * @return El estado (Activo/Inactivo).
     */
    public String getEstado() {
        return estado;
    }

    /**
     * Establece el estado de la cuenta.
     * @param estado El estado a establecer.
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }

    /**
     * Obtiene la fecha de creación del registro.
     * @return La fecha de creación.
     */
    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    /**
     * Establece la fecha de creación.
     * @param fechaCreacion La fecha a establecer.
     */
    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    /**
     * Obtiene el rol asignado al usuario.
     * @return El rol.
     */
    public Rol getRol() {
        return rol;
    }

    /**
     * Establece el rol del usuario.
     * @param rol El rol a establecer.
     */
    public void setRol(Rol rol) {
        this.rol = rol;
    }

    /**
     * Retorna el nombre completo concatenado (Nombre + Apellido).
     * @return Nombre completo del usuario.
     */
    @Transient
    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }
}
