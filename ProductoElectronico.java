/**
 * Clase Derivada (Subclase): ProductoElectronico
 * Hereda de la clase abstracta Producto e implementa comportamiento polimorfico
 * aplicando 16% de IVA mas 2% de tasa de reciclaje electronico.
 */
public class ProductoElectronico extends Producto {
    private String marca;
    private int garantiaMeses;

    public ProductoElectronico(String nombre, double precio, int stock, String marca, int garantiaMeses) {
        super(nombre, precio, stock);
        this.marca = marca;
        this.garantiaMeses = garantiaMeses;
    }

    public void extenderGarantia(int mesesAdicionales) {
        if (mesesAdicionales > 0) {
            this.garantiaMeses += mesesAdicionales;
            this.precio += this.precio * 0.05;
        }
    }

    @Override
    public double calcularPrecioFinal() {
        return precio * 1.18;
    }

    @Override
    public String obtenerCategoria() {
        return "ELECTRONICO";
    }

    @Override
    public String obtenerDetallesEspecificos() {
        return "Marca: " + marca + " | Garantia: " + garantiaMeses + " meses";
    }
}
