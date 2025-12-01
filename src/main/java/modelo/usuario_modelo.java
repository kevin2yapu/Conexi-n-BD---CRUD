/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author KEVIN
 */
public class usuario_modelo {
    private  static int idUsuario;
    private String nombres;
    private String cedula;
    private String direccion;
    private String clave;
    private int edad;

    public usuario_modelo() {
        idUsuario++;
    }

    public usuario_modelo(String nombres, String cedula, String direccion, String clave, int edad) {
        this.nombres = nombres;
        this.cedula = cedula;
        this.direccion = direccion;
        this.clave = clave;
        this.edad = edad;
    }

    public static int getIdUsuario() {
        return idUsuario;
    }

    public static void setIdUsuario(int idUsuario) {
        usuario_modelo.idUsuario = idUsuario;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    @Override
    public String toString() {
        return "DATOS DEL USUARIO" +"\n"+
                "Id:"+getIdUsuario()+"\n"+
                "Nombres:"+getNombres()+"\n"+
                "Cédula:"+getCedula()+"\n"+
                "Edad:"+getEdad()+"\n"+
                "Dirección:"+getDireccion()+"\n"+
                "Clave:"+getClave();}
    
    }
    
   

    
    
    
    
    

