/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.prueba01gestionequipaje_014v;

/**
 *
 * @author young
 */
public class Producto {
    private String codProducto, nombre, modelo;
    private double precioUni;

    public Producto(String codProducto, String nombre, String modelo, double precioUni) {
        this.codProducto = codProducto;
        this.nombre = nombre;
        this.modelo = modelo;
        this.precioUni = precioUni;
    }

    public Producto() {
    }
    
    public String getCodProducto() {
        return codProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getPrecioUni() {
        return precioUni;
    }

    public void setPrecioUni(double precioUni) {
        this.precioUni = precioUni;
    }

    public void setCodProducto(String codProducto) {
        this.codProducto = codProducto;
    }
    
    
    //(Maleta, Mochila, Bolso)
    public static boolean modeloValido(String modelo) {
        if (modelo == null) return false;
        return switch (modelo.toLowerCase()) {
            case "maleta", "mochila", "bolso" -> true;
            default -> false;
        };
    }


    @Override
    public String toString() {
        return "proucto: "+ codProducto +"/"+ nombre + " /" + modelo + "/ = $" + precioUni;
    }
}

