/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.delivery_proyecto;
import controlador.usuario_controlador;
import modelo.usuario_modelo;
import vista.vista_usuario;
/**
 *
 * @author KEVIN
 */
public class Delivery_proyecto {

    public static void main(String[] args) {
        
        usuario_modelo modelo = new usuario_modelo();
        vista_usuario vista = new vista_usuario();
        usuario_controlador controlador = new usuario_controlador(modelo, vista);
        controlador.iniciar();
    }
}

