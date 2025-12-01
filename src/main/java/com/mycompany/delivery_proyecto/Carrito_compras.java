/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.delivery_proyecto;

/**
 *
 * @author KEVIN
 */
public class Carrito_compras {
    
    private int idProducto;
    private String nombre;
    private double precio;

    public Carrito_compras() {
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return  "Producto Carrito\n"
                + "id: " + idProducto + "\n"
                + "Nombre Producto: " + nombre + "\n"
                + "Precio Producto: " + precio ;
               

       
   
    }  
}
