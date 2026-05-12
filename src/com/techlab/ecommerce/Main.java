package src.com.techlab.ecommerce;

import src.com.techlab.ecommerce.exception.ProductoNoEncontradoException;
import src.com.techlab.ecommerce.exception.StockInsuficienteException;
import src.com.techlab.ecommerce.model.Producto;
import src.com.techlab.ecommerce.service.ProductoService;
import src.com.techlab.ecommerce.ui.MenuProducto;
import src.com.techlab.ecommerce.util.Validador;
import java.util.Scanner;

public class Main {
   public Main() {
   }

   public static void main(String[] args) {
      ProductoService service = new ProductoService();
      Scanner sc = new Scanner(System.in);
      MenuProducto menu = new MenuProducto(sc, service);
      cargarDatosDePrueba(service);

      int opcion;
      do {
         menu.mostrarMenu();
         opcion = Validador.leerEntero(sc, "Elija una opción: ");

         try {
            switch (opcion) {
               case 1 -> menu.agregarProducto();
               case 2 -> menu.listarProductos();
               case 3 -> menu.buscarProducto();
               case 4 -> menu.actualizarProducto();
               case 5 -> menu.eliminarProducto();
               case 6 -> System.out.println("¡Hasta luego!");
               default -> System.out.println("Opción inválida. Elija un número del 1 al 6.");
            }
         } catch (StockInsuficienteException | ProductoNoEncontradoException e) {
            System.out.println(((RuntimeException)e).getMessage());
         } catch (IllegalArgumentException e) {
            System.out.println("Dato inválido: " + e.getMessage());
         }

         System.out.println();
      } while(opcion != 6);

      sc.close();
   }

   private static void cargarDatosDePrueba(ProductoService service) {
      service.guardar(new Producto("Arroz integral 1kg", (double)2800.0F, 40, "Almacén"));
      service.guardar(new Producto("Fideos spaghetti 500g", (double)1200.0F, 50, "Almacén"));
      service.guardar(new Producto("Leche descremada 1L", (double)1050.0F, 50, "Lacteos"));
      service.guardar(new Producto("Queso Cremoso", (double)1700.0F, 22, "Lacteos"));
      service.guardar(new Producto("Jugo de naranja 1.5L", (double)2500.0F, 35, "Bebidas"));
      service.guardar(new Producto("Agua Mineral", (double)4500.0F, 35, "Bebidas"));
      service.guardar(new Producto("Papas fritas clásicas", (double)3200.0F, 50, "Snacks"));
      service.guardar(new Producto("Helado de vainilla 1kg", (double)5850.0F, 100, "Congelados"));
      service.guardar(new Producto("Hamburguesas congeladas x4", (double)9700.0F, 20, "Congelados"));
      service.guardar(new Producto("Detergente líquido 750ml", (double)3500.0F, 15, "Limpieza"));
      System.out.println("✔ Se cargaron 10 productos de prueba.\n");
   }
}
