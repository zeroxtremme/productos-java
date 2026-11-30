/**
 * Clase Derivada (Subclase): Alimento
 * Nueva categoria que extiende Producto para demostrar escalabilidad polimorfica.
 * Los alimentos basicos estan exentos de IVA (tasa 0%).
 */
public class Alimento extends Producto {
    private String fechaCaducidad;
    private boolean esPerecedero;

    public Alimento(String nombre, double precio, int stock, String fechaCaducidad, boolean esPerecedero) {
        super(nombre, precio, stock);
        this.fechaCaducidad = fechaCaducidad;
        this.esPerecedero = esPerecedero;
    }

    public String verificarFrescura() {
        return esPerecedero ? "Requiere refrigeracion (Caduca: " + fechaCaducidad + ")"
                            : "No perecedero (Consumo pref: " + fechaCaducidad + ")";
    }

    @Override
    public double calcularPrecioFinal() {
        return precio;
    }

    @Override
    public String obtenerCategoria() {
        return "ALIMENTO";
    }

    @Override
    public String obtenerDetallesEspecificos() {
        return verificarFrescura();
    }
}
