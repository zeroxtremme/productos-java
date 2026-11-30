public abstract class Producto implements Inventariable {
    protected String nombre;
    protected double precio;
    protected int stock;

    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public void vender(int cantidad) {
        if (cantidad <= stock && cantidad > 0) {
            stock -= cantidad;
            System.out.println("Vendido: " + cantidad + " unidades de " + nombre);
        } else {
            System.out.println("Stock insuficiente para vender " + nombre);
        }
    }

    public void reabastecer(int cantidad) {
        if (cantidad > 0) {
            stock += cantidad;
            System.out.println("Reabastecido: +" + cantidad + " unidades de " + nombre);
        }
    }

    @Override
    public double calcularValorInventario() {
        return calcularPrecioFinal() * stock;
    }

    public abstract String obtenerDetallesEspecificos();

    public void mostrarInfo() {
        System.out.printf("[%s] %s | Base: $%.2f | Final c/Imp: $%.2f | Stock: %d | %s%n",
                obtenerCategoria(), nombre, precio, calcularPrecioFinal(), stock, obtenerDetallesEspecificos());
    }
}
