/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.prueba01gestionequipaje_014v;
import java.time.LocalDate;
/**
 *
 * @author young
 */
public class Vendedor {
    private String rut, nombre, codVendedor;
    private LocalDate ingresoVendedor;
    private Zona zona;

    public Vendedor(String rut, String nombre, String codVendedor, LocalDate ingresoVendedor, Zona zona) {
        this.rut = rut;
        this.nombre = nombre;
        this.codVendedor = codVendedor;
        this.ingresoVendedor = ingresoVendedor;
        this.zona = zona;
    }

    public Vendedor() {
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

    public String getCodVendedor() {
        return codVendedor;
    }

    public void setCodVendedor(String codVendedor) {
        this.codVendedor = codVendedor;
    }

    public LocalDate getIngresoVendedor() {
        return ingresoVendedor;
    }

    public void setIngresoVendedor(LocalDate ingresoVendedor) {
        this.ingresoVendedor = ingresoVendedor;
    }

    public Zona getZona() {
        return zona;
    }

    public void setZona(Zona zona) {
        this.zona = zona;
    }

    //Metodo validador de fehca de ingrreso del vendedor
    public boolean esFechaIngresoValida() {
        return ingresoVendedor != null && !ingresoVendedor.isAfter(LocalDate.now());
    }
    
    @Override
    public String toString() {
        return "Vendedor: " + nombre + " (Nº" + codVendedor + ", RUT: " + rut + ")";
    }
}