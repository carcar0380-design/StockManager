package com.stockmanager.modelo;

import jakarta.persistence.*;

// Indicamos que Usuario es una entidad de la base de datos.
@Entity

// Relacionamos la clase con la tabla products de MySQL.
@Table(name="usuarios")

public class Usuario {
    @Id
    // GeneratedValue indica que el identificador se genera automáticamente y IDENTITY delega la generación del identificador en MySQL.
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Integer id;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "correo_electronico")
    private String correoElectronico;

    @Column(name = "contraseña")
    private String contraseña;

    @Column(name = "rol")
    private String rol;

    public Usuario(){
    }

    public Usuario(Integer id,String nombre,String correo_electronico,String contraseña,String rol){
        this.nombre = nombre;
        this.correoElectronico = correo_electronico;
        this.contraseña = contraseña;
        this.rol = rol;
    }

    public Integer getId(){
        return id;
    }

    public String getNombre(){
        return nombre;
    }

    public String getCorreoElectronico(){
        return correoElectronico;
    }

    public String getContraseña(){
        return contraseña;
    }

    public String getRol(){
        return rol;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public void setCorreoElectronico(String correoElectronico){
        this.correoElectronico = correoElectronico;
    }

    public void setContraseña(String contraseña){
        this.contraseña = contraseña;
    }

    public void setRol(String rol){
        this.rol = rol;
    }
}

