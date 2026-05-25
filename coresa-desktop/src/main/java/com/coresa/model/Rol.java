package com.coresa.model;

import jakarta.persistence.*;

/**
 * Representa la entidad Rol mapeada a la tabla 'rol' en la base de datos.
 * Esta clase define los roles que un usuario puede tener en el sistema,
 * como Cajero o Administrador.
 */
@Entity
@Table(name = "rol")
public class Rol {

    /**
     * Identificador único del rol.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_rol")
    private Integer idRol;

    /**
     * Nombre descriptivo del rol (ej. "Cajero", "Administrador").
     */
    @Column(name = "nombre_rol", nullable = false, unique = true, length = 50)
    private String nombreRol;

    /**
     * Breve descripción de los permisos o propósito del rol.
     */
    @Column(name = "descripcion", length = 150)
    private String descripcion;

    /**
     * Estado del rol dentro del sistema (Activo o Inactivo).
     */
    @Column(name = "estado", nullable = false, columnDefinition = "ENUM('Activo','Inactivo')")
    private String estado = "Activo";

    /**
     * Constructor vacío requerido por JPA.
     */
    public Rol() {
    }

    /**
     * Obtiene el identificador del rol.
     * @return El ID del rol.
     */
    public Integer getIdRol() {
        return idRol;
    }

    /**
     * Establece el identificador del rol.
     * @param idRol El ID a establecer.
     */
    public void setIdRol(Integer idRol) {
        this.idRol = idRol;
    }

    /**
     * Obtiene el nombre del rol.
     * @return El nombre del rol.
     */
    public String getNombreRol() {
        return nombreRol;
    }

    /**
     * Establece el nombre del rol.
     * @param nombreRol El nombre del rol a establecer.
     */
    public void setNombreRol(String nombreRol) {
        this.nombreRol = nombreRol;
    }

    /**
     * Obtiene la descripción del rol.
     * @return La descripción.
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Establece la descripción del rol.
     * @param descripcion La descripción a establecer.
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Obtiene el estado del rol.
     * @return El estado.
     */
    public String getEstado() {
        return estado;
    }

    /**
     * Establece el estado del rol.
     * @param estado El estado a establecer (Activo o Inactivo).
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }
}
