public class Alimento extends Producto {
    private String fechaCaducidad;
    private boolean esPerecedero;

    public Alimento(String nombre, double precio, int stock, String fechaCaducidad, boolean esPerecedero) {
        super(nombre, precio, stock);
        this.fechaCaducidad = fechaCaducidad;
        this.esPerecedero = esPerecedero;
    }

    public String verificarEstado() {
        return esPerecedero ? "Refrigerado (Caduca: " + fechaCaducidad + ")"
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
        return verificarEstado();
    }
}
