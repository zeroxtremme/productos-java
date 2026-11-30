import java.util.ArrayList;
import java.util.List;

/**
 * Clase Principal: Main
 * Demuestra el polimorfismo almacenando distintas subclases dentro de una
 * coleccion tipada con la clase abstracta Producto e invocando metodos comunes.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GESTION DE INVENTARIOS (POLIMORFISMO) ===\n");

        List<Producto> inventario = new ArrayList<>();

        ProductoElectronico laptop = new ProductoElectronico("Laptop Pro 15", 850.00, 8, "Lenovo", 12);
        Accesorio mouse = new Accesorio("Mouse Optico", 20.00, 15, "USB-C / Bluetooth", "Windows / macOS");
        Alimento cafe = new Alimento("Cafe Organico 1kg", 18.50, 25, "2027-06-15", false);

        inventario.add(laptop);
        inventario.add(mouse);
        inventario.add(cafe);

        System.out.println("--- Catalogo Inicial (Despacho Dinamico) ---");
        for (Producto p : inventario) {
            p.mostrarInfo();
        }

        System.out.println("\n--- Movimientos y Ajustes Especializados ---");
        laptop.vender(3);
        laptop.extenderGarantia(12);
        mouse.reabastecer(5);
        mouse.aplicarDescuentoLote(15);
        cafe.vender(5);

        System.out.println("\n--- Valuacion Final Polimorfica del Inventario ---");
        double valorTotalAlmacen = 0.0;
        for (Producto p : inventario) {
            p.mostrarInfo();
            valorTotalAlmacen += p.calcularValorInventario();
        }
        System.out.printf("%nVALOR TOTAL DEL INVENTARIO (CON IMPUESTOS): $%.2f%n", valorTotalAlmacen);
    }
}
