/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import modelo.usuario_modelo;
import vista.vista_usuario;


import modelo.usuario_modelo;

/**
 *
 * @author KEVIN
 */
public class usuario_controlador {
    private usuario_modelo modelo;
    private vista_usuario vista;

    public usuario_controlador() {
        
    }
    public usuario_controlador(usuario_modelo modelo, vista_usuario vista) {
        this.modelo = modelo;
        this.vista = vista;
    }
    //MÉTODOS
    public void generarUsuario(){
        
        String nombre=vista.getCampoNombre();
        String cedula=vista.getCampoCedula();
        String direccion=vista.getCampoDireccion();
        int edad=vista.getCampoEdad();
        String clave=vista.getCampoClave();
      
        if(nombre.isEmpty()||cedula.isEmpty()||direccion.isEmpty()||
                clave.isEmpty()||edad>0){
            vista.mostrarMensaje("CAMPOS OBLIGATORIOS Y LA CÉDULA DEBE SER MAYOR A 0");
            return;
        }
   
        usuario_modelo nuevoUsuario=new usuario_modelo( nombre, cedula, direccion, clave, edad);
    
        vista.setCampoResultado(nuevoUsuario.toString());
    }
     public void iniciar() {
      
        vista.getCampoCrear().addActionListener(e -> generarUsuario());
        //pv.getBtnListar().addActionListener(e -> actualizarListaPersonas());

        
        vista.setVisible(true);
        
    }
    
}
