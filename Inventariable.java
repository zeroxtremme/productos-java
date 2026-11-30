/**
 * Interfaz: Inventariable
 * Define el contrato comun que debe implementar cualquier articulo del sistema
 * para garantizar operaciones uniformes de valuacion y clasificacion polimorfica.
 */
public interface Inventariable {
    double calcularPrecioFinal();
    double calcularValorInventario();
    String obtenerCategoria();
}
