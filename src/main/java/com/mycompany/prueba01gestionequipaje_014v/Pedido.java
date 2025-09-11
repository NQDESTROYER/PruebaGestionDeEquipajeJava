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
public class Pedido {
    private Cliente cliente;
    private Producto producto;
    private Vendedor vendedor;
    private int cantidad;
    private LocalDate fechaPedido;

    public Pedido(Cliente cliente, Producto producto, Vendedor vendedor, int cantidad, LocalDate fechaPedido) {
        this.cliente = cliente;
        this.producto = producto;
        this.vendedor = vendedor;
        this.cantidad = cantidad;
        this.fechaPedido = fechaPedido;
    }

    public Pedido() {
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public Vendedor getVendedor() {
        return vendedor;
    }

    public void setVendedor(Vendedor vendedor) {
        this.vendedor = vendedor;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public LocalDate getFechaPedido() {
        return fechaPedido;
    }

    public void setFechaPedido(LocalDate fechaPedido) {
        this.fechaPedido = fechaPedido;
    }
    //metodo para el valor del producto antes de los descuentos
    public double calcularTotalB()  //{}
    {
        return cantidad  * producto.getPrecioUni();
    }
    // Metodo para los descuentos
    public double calcularDescuento() {
        double totalBruto = calcularTotalB();
        double descuento = 0;
        
        if (cliente.mayor65()) {
            descuento = totalBruto * 0.5;
        }
        
        double totalConDescuento = totalBruto - descuento;
        
        if (totalConDescuento > 120000){
            descuento += totalConDescuento * 0.25;
        } else if (totalConDescuento > 60000){
            descuento += totalConDescuento * 0.15;
        }
        return descuento;
    }
    //Metodo para sacar el valor con los descuentos aplicados
    public double totalNeto()   //&&
    {
        return calcularTotalB() - calcularDescuento();
    }
    //Metodo para ver el estado del pedido con las validaciones
    public String estadoPedido() {
        if (cliente.validarEdad() && cliente.nombreNoVacio()) {
            return "Confirmado";
        } else {
            return "Pendiente";
        }
    }

    @Override
    public String toString() {
        return "Pedido de: " + cliente.getNombre() +
               " / Producto: " + producto.getNombre() +
               " / Cantidad: " + cantidad +
               " / Bruto: " + calcularTotalB() +
               " / Neto: " + totalNeto() +
               " / Estado: " + estadoPedido();
    }
}
