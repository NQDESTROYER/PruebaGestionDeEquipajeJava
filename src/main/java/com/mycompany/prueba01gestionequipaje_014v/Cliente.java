/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.prueba01gestionequipaje_014v;
/**
 *
 * @author young
 */
public class Cliente{
    private String rut;
    private String nombre;
    private int edad;

    public Cliente(String rut, String nombre, int edad) {
        this.rut = rut;
        this.nombre = nombre;
        this.edad = edad;
    }

    public Cliente() {
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
    //Metodo que me valida la edad
    public boolean validarEdad() {
        return edad >= 18 && edad < 80;
    }
    //igual que este
    public boolean mayor65()
    {
        return edad > 65;
    }
    //Metodo que verifica el nombre 
    public boolean nombreNoVacio() 
    {
    return nombre != null && !nombre.trim().isEmpty();
    }
    
    @Override
    public String toString() 
    {
        return "/cliente: " + nombre + "/rut: " + rut + "/edad: " + edad + "/";
    }
}