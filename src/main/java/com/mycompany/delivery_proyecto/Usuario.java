/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.delivery_proyecto;

/**
 *
 * @author KEVIN
 */
public class Usuario {

    private  static int IdUsuario;
    private String nombre;
    private String apellido;
    private String correo;
    private String telefono;

    public Usuario() {
        IdUsuario++;
    }

    public Usuario(int IdUsuario, String nombre, String apellido, String correp, String telefono) {
        this.IdUsuario = IdUsuario;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.telefono = telefono;
    }

    public int getIdUsuairo() {
        return IdUsuario;
    }

    public void setIdUsuairo(int IdUsuairo) {
        this.IdUsuario = IdUsuairo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getcorreo() {
        return correo;
    }

    public void setcorreo(String email) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String imprimirUsuario() {
        return "Ingrese sus datos\n"
                + "idUsuario: " + IdUsuario + "\n"
                + "Nombre: " + nombre + "\n"
                + "Apellido: " + apellido + "\n"
                + "Correo: " + correo + "\n"
                + "Telefono: " + telefono;
    }

}
