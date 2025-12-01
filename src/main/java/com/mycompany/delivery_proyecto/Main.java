/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.delivery_proyecto;

/**
 *
 * @author KEVIN
 */
public class Main {
    public static void main(String[] args) {
        Usuario u=new Usuario(1,"kevin","Yapu", "yapu@gmail.com", "0999856436");
        u.imprimirUsuario();
        //System.out.println(usuario.usuario);
        
        Restaurante r=new Restaurante(1, "Cucharita","0998456231","Ibarra");
        r.imprimirRestaurante();
        
        Menu m=new Menu(1, "Arroz con pollo","Con maduro", 2.50,"segundos");
        m.imprimirMenu();
        
        Pedido p = new Pedido(1, "kevin", "cucharita", "seco de pollo", "Juan c", "Ibarra", 2.50);
        p.getIdPedido();
    }
}
