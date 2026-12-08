public class RopaAbrigo extends Producto {
    private String talla;

    public RopaAbrigo(String codigo, String nombre, int cantidad, String talla) {
        super(codigo, nombre, cantidad);
        this.talla = talla;
    }

    @Override
    public String obtenerDetalleEntrega() {
        return "Abrigo: " + nombre + " | Talla: " + talla;
    }

    @Override
    public String toString() {
        return super.toString() + " | Talla: " + talla;
    }
}