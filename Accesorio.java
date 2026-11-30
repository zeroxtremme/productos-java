/**
 * Clase Derivada (Subclase): Accesorio
 * Hereda de Producto e implementa calculo polimorfico con IVA estandar (16%).
 */
public class Accesorio extends Producto {
    private String tipoConexion;
    private String compatibleCon;

    public Accesorio(String nombre, double precio, int stock, String tipoConexion, String compatibleCon) {
        super(nombre, precio, stock);
        this.tipoConexion = tipoConexion;
        this.compatibleCon = compatibleCon;
    }

    public void aplicarDescuentoLote(double porcentaje) {
        if (stock >= 10 && porcentaje > 0 && porcentaje <= 50) {
            precio -= precio * (porcentaje / 100.0);
        }
    }

    @Override
    public double calcularPrecioFinal() {
        return precio * 1.16;
    }

    @Override
    public String obtenerCategoria() {
        return "ACCESORIO";
    }

    @Override
    public String obtenerDetallesEspecificos() {
        return "Conexion: " + tipoConexion + " | Compatible: " + compatibleCon;
    }
}
