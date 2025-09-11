Descripción

Este sistema permite:

Registrar clientes con su equipaje (tipo, peso, fecha de nacimiento).

Registrar productos con nombre, modelo y precio.

Registrar vendedores asignados a zonas geográficas.

Crear pedidos que calculan:

Total bruto

Descuentos según edad y monto del pedido

Total neto

Verificar si el pedido está confirmado según reglas de validación.

Estructura
src/
 └ com.mycompany.prueba01gestionequipaje_014v/
      ├ Cliente.java
      ├ Producto.java
      ├ Vendedor.java
      ├ Zona.java
      ├ Pedido.java
      └ Prueba01GestionEquipaje_014v.java
pom.xml

Cómo usar / Ejecutar

Clona este repositorio.

Asegúrate de tener Java 8 o superior instalado.

Compila el proyecto (si usas Maven, mvn compile).

Ejecuta la clase principal:

# java com.mycompany.prueba01gestionequipaje_014v.Prueba01GestionEquipaje_014v

Validaciones y reglas de negocio

Clientes: nombre no vacío; edad calculada a partir de fecha de nacimiento.

Equipaje: tipo debe ser “maleta”, “bolso” o “mochila”; límite de peso según tipo.

Productos: modelo válido (“maleta”, “mochila”, “bolso”).

Vendedores: nombre no vacío; fecha de ingreso no posterior al día actual.

Pedidos:

Descuento del 50% si cliente mayor de 65 años.

Descuento adicional si el valor bruto después del primer descuento supera ciertos umbrales.

Pedidos solo “confirmados” si pasan todas las validaciones.
