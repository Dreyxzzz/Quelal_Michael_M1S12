public class ProductoAseo extends Producto {
    private boolean esToxico;

    public ProductoAseo(String codigo, String nombre, int cantidad, boolean esToxico) {
        super(codigo, nombre, cantidad);
        this.esToxico = esToxico;
    }

    @Override
    public String obtenerDetalleEntrega() {
        return "Aseo: " + nombre + " | Toxico: " + esToxico;
    }

    @Override
    public String toString() {
        return super.toString() + " | Toxico: " + esToxico;
    }
}