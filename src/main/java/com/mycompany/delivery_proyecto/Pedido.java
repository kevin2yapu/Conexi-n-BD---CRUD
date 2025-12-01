/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.delivery_proyecto;

/**
 *
 * @author KEVIN
 */
public class Pedido {
    private int idPedido;
    private String usuario;             
    private String restaurante;    
    private String detalle;
    private String repartidor;         
    private String direccionEntrega; 
    private double total;

    public Pedido() {
    }

    public Pedido(int idPedido, String usuario, String restaurante, String detalle, String repartidor, String direccionEntrega, double total) {
        this.idPedido = idPedido;
        this.usuario = usuario;
        this.restaurante = restaurante;
        this.detalle = detalle;
        this.repartidor = repartidor;
        this.direccionEntrega = direccionEntrega;
        this.total = total;
    }

    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getRestaurante() {
        return restaurante;
    }

    public void setRestaurante(String restaurante) {
        this.restaurante = restaurante;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    public String getRepartidor() {
        return repartidor;
    }

    public void setRepartidor(String repartidor) {
        this.repartidor = repartidor;
    }

    public String getDireccionEntrega() {
        return direccionEntrega;
    }

    public void setDireccionEntrega(String direccionEntrega) {
        this.direccionEntrega = direccionEntrega;
    }

    public double gettotal() {
        return total;
    }

    public void settotal(double total) {
        this.total = total;
    }
    
    
    public String imprimirpedido() {
        return "Ingrese los Datos de su Pedido\n"
                + "idPedido: " + idPedido  + "\n"
                + "Usuario: " + usuario + "\n"
                + "Restaurante: " + restaurante + "\n"
                + "Detalle: " + detalle + "\n"
                + "Repartidor: " + repartidor + "\n"
                + "Direccion de Entrega" + direccionEntrega + "\n"
                + "Total" + total;
    }
    
}
