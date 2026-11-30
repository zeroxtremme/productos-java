import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GESTION DE INVENTARIOS (POLIMORFISMO) ===\n");

        List<Producto> inventario = new ArrayList<>();
        Electronico laptop = new Electronico("Laptop Pro 15", 850.00, 8, "Lenovo", 12);
        Alimento cafe = new Alimento("Cafe Organico 1kg", 18.50, 25, "2027-06-15", false);
        Ropa chamarra = new Ropa("Chamarra Impermeable", 60.00, 12, "L", "Poliester Termico");

        inventario.add(laptop);
        inventario.add(cafe);
        inventario.add(chamarra);

        System.out.println("--- Catalogo Inicial (Invocacion Polimorfica) ---");
        for (Producto p : inventario) {
            p.mostrarInfo();
        }

        System.out.println("\n--- Movimientos de Inventario y Ajustes Especializados ---");
        laptop.vender(3);
        laptop.extenderGarantia(12);
        cafe.vender(5);
        chamarra.reabastecer(8);
        chamarra.aplicarDescuentoTemporada(10);

        System.out.println("\n--- Valuacion Final Polimorfica del Almacen ---");
        double valorTotalInventario = 0.0;
        for (Producto p : inventario) {
            p.mostrarInfo();
            valorTotalInventario += p.calcularValorInventario();
        }
        System.out.printf("%nVALOR TOTAL DEL INVENTARIO (CON IMPUESTOS): $%.2f%n", valorTotalInventario);
    }
}
