public class Ropa extends Producto {
    private String talla;
    private String material;

    public Ropa(String nombre, double precio, int stock, String talla, String material) {
        super(nombre, precio, stock);
        this.talla = talla;
        this.material = material;
    }

    public void aplicarDescuentoTemporada(double porcentaje) {
        if (porcentaje > 0 && porcentaje <= 50) {
            this.precio -= this.precio * (porcentaje / 100.0);
        }
    }

    @Override
    public double calcularPrecioFinal() {
        return precio * 1.16;
    }

    @Override
    public String obtenerCategoria() {
        return "ROPA";
    }

    @Override
    public String obtenerDetallesEspecificos() {
        return "Talla: " + talla + " | Material: " + material;
    }
}
