package sistemadegestiondeinventarios;

import java.util.Scanner;

public class SistemaDeGestionDeInventarios {

    public static void main(String[] args) {
    
 
   // Variables para almacenar la información del producto.
   int cantidadProductos = 0;
   int cantidadCompra = 0;
   String nombreProducto = "";
   String tamanoProducto = "";
   double precioProducto = 0;
   double costoTotal = 0; //Guarda el valor final que debe pagar el usuario.
   double descuento = 0;
   // Variables booleanas para controlar el estado del producto.
   boolean enOferta = false; //Indica si el producto se encuentra en oferta (true o false).¿
   boolean productoRegistrado = false; //Indica si ya se ha registrado un producto en el sistema.
   
   // Variable para controlar las opciones del menú.
   int opcion = 0;
    
   // Se crea el objeto Scanner para capturar datos del teclado.
   Scanner teclado = new Scanner (System.in);
   
   /* Preguntar por teclado mediante el menu si desea agregar informacion de un producto 
        o desea comprar y saber el costo total de su compra */
   // while para repetir el menu y comprar o agregar despues
   // switch para cada opcion del menu 
   
  // Aquí comienza el menú principal del inventario.
  while(opcion != 3){
   
        System.out.println("---- BIENVENIDO.----");
        System.out.println("¿Que desea realizar?");
        System.out.println("1. Agregar nuevo producto.");
        System.out.println("2. Comprar y saber el costo total de mi compra.");
        System.out.println("3. Salir");
        System.out.println("Seleccione una opcion:");
        
       opcion = teclado.nextInt();
        
         switch (opcion){    // Se utiliza switch para ejecutar la opción seleccionada.
         
             case 1: //informacion que usuario necesita completar para agregar producto 
         
                 System.out.println("Agregar nuevo producto");
                 
                 System.out.println("Ingrese el nombre del producto");  
                 teclado.nextLine(); // consumir salto de linea pendiente
                 nombreProducto = teclado.nextLine(); // leer el nombre
                 
                 System.out.println("Ingrese el tamano del producto");
                 tamanoProducto = teclado.nextLine();
                 
                 System.out.println("Ingrese la cantidad de unidades para el inventario");
                 cantidadProductos = teclado.nextInt();
                 
                 System.out.println("Ingrese el precio por unidad");
                 precioProducto = teclado.nextDouble();
                 
                 System.out.println("¿El producto esta en oferta? (true/false)");
                 enOferta = teclado.nextBoolean();
                 
                 System.out.println("Producto registrado correctamente.");
                 productoRegistrado = true; // confirma y guarda el producto en el sistema
                 
                 break;
         
             case 2:  // informa al usuario de los productos disponible y factura
                 
                 System.out.println("Comprar y saber el costo total de mi compra");
                 
                 costoTotal = costoTotal - descuento; 
                 cantidadProductos = cantidadProductos - cantidadCompra;
                 
                 if (productoRegistrado){ //informa del producto  y sus caracteristica que esta guardado en el sistema
                 
                 System.out.println("----PRODUCTO DISPONIBLE----");
                 System.out.println("producto:" + nombreProducto);
                 System.out.println("Tamano:" + tamanoProducto);
                 System.out.println("Precio unidad: $" + precioProducto);
                 System.out.println("Unidades disponibles:" + cantidadProductos);
                 
                 System.out.println("¿Cuantas unidades de:" + nombreProducto + " desea comprar?");
                 
                 cantidadCompra = teclado.nextInt();
                 
                // Validar que la cantidad sea correcta
                 if (cantidadCompra > 0 && cantidadCompra <= cantidadProductos) { 
                     
                     //calcula el total segun precio x ud y cantidad deseada
                     costoTotal = cantidadCompra * precioProducto; 
                     
                     // Calcular descuento del 10%
                     if (enOferta) {
                        descuento = costoTotal * 0.10;
                         } else {
                              descuento = 0;
                     }
                     
                     // aplica descuento si corresponde
                     costoTotal = costoTotal - descuento;
                     cantidadProductos = cantidadProductos - cantidadCompra;
                     
                        System.out.println("----REPORTE DE COMPRA----");
                        System.out.println("Producto:" + nombreProducto);
                        System.out.println("Tamano:" + tamanoProducto);
                        System.out.println("Cantidad comprada:" + cantidadCompra);
                        System.out.println("Precio por unidad: $" + precioProducto);
                        System.out.println("Descuento:" + descuento);
                        System.out.println("TOTAL A PAGAR: $" + costoTotal);
                        
                 } else {// confirma disponibilidad
                     System.out.println("cantidad no valida o inventario insuficiente."); 
                 }
                        
                 } else { // pide la usuario un producto en almacensi no reconoce ninguno guardado
                     System.out.println("primero debe registrar un producto en la opcion 1.");              
                 }
                 
                 break;
    
                 
             case 3:
                 System.out.println("---GRACIAS POR UTILIZAR EL SISTEMA.---");
                 break;
                 
                 
             default:
                 System.out.println("Opcion no valida.");
         
         
        // Se cierra el Scanner al finalizar el programa.
          }
     }
        teclado.close();
  }
}
