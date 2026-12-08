import java.time.LocalDate;

public class Alimento extends Producto {
    private LocalDate fechaCaducidad;

    public Alimento(String codigo, String nombre, int cantidad, LocalDate fechaCaducidad) {
        super(codigo, nombre, cantidad);
        this.fechaCaducidad = fechaCaducidad;
    }

    public boolean estaCaducado() {
        return fechaCaducidad != null && fechaCaducidad.isBefore(LocalDate.now());
    }

    // IA: sobrescritura con @Override para validar caducidad antes de llamar a super.despachar
    @Override
    public void despachar(int monto) {
        if (estaCaducado()) {
            throw new IllegalStateException("Alimento caducado: " + nombre);
        }
        super.despachar(monto);
    }

    @Override
    public String obtenerDetalleEntrega() {
        return "Alimento: " + nombre + " | Caduca: " + fechaCaducidad;
    }

    @Override
    public String toString() {
        return super.toString() + " | Caduca: " + fechaCaducidad;
    }
}