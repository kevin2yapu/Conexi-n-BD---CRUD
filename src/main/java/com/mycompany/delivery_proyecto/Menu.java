/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.delivery_proyecto;

/**
 *
 * @author KEVIN
 */
public class Menu {
     private int idMenu;
    private String nombre;
    private String descripcion;
    private double precio;
    private String categoria;

    public Menu() {
    }

    public Menu(int idMenu, String nombre, String descripcion, double precio, String categoria) {
        this.idMenu = idMenu;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.categoria = categoria;
    }

    public int getIdMenu() {
        return idMenu;
    }

    public void setIdMenu(int idMenu) {
        this.idMenu = idMenu;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
    
    public String imprimirMenu() {
        return "Ingrese su Menú\n"
                + "idMenu: " + idMenu  + "\n"
                + "Nombre: " + nombre + "\n"
                + "Descripcion: " + descripcion + "\n"
                + "Precio: " + precio + "\n"
                + "Categoria: " + categoria;
    }
    
}
