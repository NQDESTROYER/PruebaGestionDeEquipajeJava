/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.prueba01gestionequipaje_014v;
import java.time.LocalDate;
import java.util.Scanner;
import com.mycompany.prueba01gestionequipaje_014v.Cliente;
import com.mycompany.prueba01gestionequipaje_014v.Vendedor;
import com.mycompany.prueba01gestionequipaje_014v.Producto;
import com.mycompany.prueba01gestionequipaje_014v.Zona;
import com.mycompany.prueba01gestionequipaje_014v.Pedido;

/**
 *
 * @author young
 */
public class Prueba01GestionEquipaje_014v {
    private static Cliente[] clientes = new Cliente[10];
    private static Vendedor[] vendedores = new Vendedor[10];
    private static Producto[] productos = new Producto[10];
    private static Pedido[] pedidos = new Pedido[10];

    private static int indiceClientes = 0;
    private static int indiceVendedores = 0;
    private static int indiceProductos = 0;
    private static int indicePedidos = 0;
    
     private static final Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        int opcion;
        do {
            System.out.println("=== SISTEMA DE PEDIDOS DE EQUIPAJE Y ACCESORIOS DE VIAJE ===");
            System.out.println("1. Ingresar Cliente");
            System.out.println("2. Ingresar Vendedor");
            System.out.println("3. Ingresar Producto");
            System.out.println("4. Generar Pedido");
            System.out.println("5. Mostrar Pedidos");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1 -> ingresarCliente();
                case 2 -> ingresarVendedor();
                case 3 -> ingresarProducto();
                case 4 -> generarPedido();
                case 5 -> mostrarPedidos();
                case 6 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción invalida. Intente nuevamente");
            }
            System.out.println();
        } while (opcion != 6);
    }
    
    private static void presionarEnter() 
    {
        System.out.println("Presione Enter para continuar...");
        sc.nextLine();
    }
    
    private static void ingresarCliente()
    {
        System.out.println("--- INGRESO DE CLIENTE ---");
        
        System.out.println("ingrese rut del cliente: ");
        String rut = sc.nextLine();
        
        String nombre;
        do{
            System.out.println("ingrese nombre del cliente: ");
            nombre = sc.nextLine();
            if (nombre.trim().isEmpty()){
                System.out.println("ERROR: el nombre no puede estar vacio");
            }
        } while (nombre.trim().isEmpty());
        int edad;
        do {
            System.out.println("ingrese edad del cliente: ");
            edad = sc.nextInt();
            sc.nextLine();
            if (edad < 18 && edad >= 80) {
                System.out.println("ERROR: ingrse edad mayor a 18 menor a 80");
            }
        }while (edad < 18 && edad >= 80);
        
        clientes[indiceClientes++] = new Cliente (rut, nombre, edad);
        System.out.println("Cliente ingresado con EXITO");
        presionarEnter();  
    }
    
    private static void ingresarVendedor()
    {
        System.out.println("--- INGRESO DE VENDEDOR ---");
        
        System.out.println("ingrese rut del vendedor: ");
        String rut = sc.nextLine();
        
        String nombre;
        do {
                System.out.println("ingrese nombre del vendedor: ");
                nombre = sc.nextLine();
                if (nombre.trim().isEmpty()) {
                    System.out.println("Nombre no puede estar vacío.");
            }
        } while (nombre.trim().isEmpty());
        
        System.out.println("ingrese codigo del vendedor: ");
        String cod = sc.nextLine();
        
        LocalDate ingreso;
         do {
            System.out.print("Ingrese fecha de ingreso (AAAA-MM-DD): ");
            ingreso = LocalDate.parse(sc.nextLine());
            if (ingreso.isAfter(LocalDate.now())) {
                System.out.println("Fecha de ingreso no puede ser despues de hoy");
            }
        } while (ingreso.isAfter(LocalDate.now()));
         
         System.out.println("ingrese codigo de zona: ");
         String codZona = sc.nextLine();
         System.out.println("ingrese nombre de zona: ");
         String nomZona = sc.nextLine();
         System.out.println("ingrese ciudad: ");
         String ciudad = sc.nextLine();
         
         Zona zona = new Zona(codZona, nomZona, ciudad);
         vendedores[indiceVendedores++] = new Vendedor(rut, nombre, cod, ingreso, zona);
         System.out.println("vendedor registrado con EXITO");
         presionarEnter();
    }
    
    private static void ingresarProducto() 
    {
        System.out.println("--- INGRESO DE PRODUCTO ---");

        System.out.print("ingrese código del producto: ");
        String cod = sc.nextLine();

        System.out.print("ingrese nombre del producto: ");
        String nombre = sc.nextLine();

        String tipo;
        do {
            System.out.print("ingrese tipo (Maleta/Mochila/Bolso): ");
            tipo = sc.nextLine();
            if (!Producto.modeloValido(tipo)) {
                System.out.println("ERROR: Debe ser Maleta, Mochila o Bolso");
            }
        } while (!Producto.modeloValido(tipo));

        double precio;
        do {
            System.out.print("ingrese precio unitario: ");
            precio = sc.nextDouble();
            sc.nextLine(); 
            if (precio <= 0) {
                System.out.println("ERROR: El precio debe ser mayor a 0");
            }
        } while (precio <= 0);

        productos[indiceProductos++] = new Producto(cod, nombre, tipo, precio);
        System.out.println("Producto registrado con EXITO");
        presionarEnter();
    }
    private static void generarPedido()
    {
        System.out.println("--- GENERAR PEDIDO ---");
        
        if (indiceClientes == 0 || indiceVendedores == 0 || indiceProductos == 0){
            System.out.println("Debe ingresar al menos un cliente, un vendedor y un producto primero.");
                presionarEnter();
        }
        
        System.out.println("seleccione un cliente: ");
        for (int i = 0; i < indiceClientes; i++) {
            System.out.println(i + "." + vendedores[i].getNombre());
        }
        int xCliente = sc.nextInt();
        sc.nextLine();
        
        System.out.println("seleccione un vendedor: ");
        for (int i = 0; i < indiceVendedores; i++) {
            System.out.println(i + "." + vendedores[i].getNombre());
        }
        int xVendedor = sc.nextInt();
        sc.nextLine();
        
        System.out.println("seleccione un producto: ");
        for (int i = 0; i < indiceProductos; i++) {
            System.out.println(i + "." + productos[i].getNombre());
        }
        int xProducto = sc.nextInt();
        sc.nextLine();
        
        System.out.println("ingrese la cantidad: ");
        int cantidad = sc.nextInt();
        sc.nextLine();
        
        LocalDate fecha = LocalDate.now();
        
        Pedido pedido = new Pedido(clientes[xCliente], productos[xProducto], vendedores[xVendedor], cantidad, fecha);
        pedidos[indicePedidos++] = pedido;
        
        System.out.println("Pedido registrado con EXITO");
        System.out.println(pedido);
        presionarEnter();
    }
    
    private static void mostrarPedidos() 
    {
        System.out.println("--- LISTADO DE PEDIDOS ---");
        if (indicePedidos == 0){
            System.out.println("no hay ningun pedido");
        }else{ 
            for(int i = 0; i < indicePedidos; i++) {
            }
        }
        presionarEnter();
    }
}
    



