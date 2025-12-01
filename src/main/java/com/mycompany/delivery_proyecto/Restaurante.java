/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.delivery_proyecto;

/**
 *
 * @author KEVIN
 */
public class Restaurante {
    private int idRestaurante;
    private String nombre;
    private String telefono;
    private String direccion;

    public Restaurante() {
    }

    public Restaurante(int idRestaurante, String nombre, String telefono, String direccion) {
        this.idRestaurante = idRestaurante;
        this.nombre = nombre;
        this.telefono = telefono;
        this.direccion = direccion;
    }

    public int getIdRestaurante() {
        return idRestaurante;
    }

    public void setIdRestaurante(int idRestaurante) {
        this.idRestaurante = idRestaurante;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    
    public String imprimirRestaurante() {
        return "Ingrese los datos del Restaurante\n"
                + "idRestaurante: " + idRestaurante + "\n"
                + "Nombre: " + nombre + "\n"
                + "Telefono: " + telefono + "\n"
                + "Dirección: " + direccion;
    }
    
    
}
