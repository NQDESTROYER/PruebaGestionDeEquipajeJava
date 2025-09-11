/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.prueba01gestionequipaje_014v;

/**
 *
 * @author young         // {}
 */
public class Zona {
    private String codZona, nombre, ciudad;

    public Zona(String codZona, String nombre, String ciudad) {
        this.codZona = codZona;
        this.nombre = nombre;
        this.ciudad = ciudad;
    }

    public String getCodZona() {
        return codZona;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCiudad() {
        return ciudad;
    }
    
    @Override
    public String toString() 
    {
        return "/Zona: " + codZona + "/" + nombre + "/" + ciudad + "/";
    }
    
}
